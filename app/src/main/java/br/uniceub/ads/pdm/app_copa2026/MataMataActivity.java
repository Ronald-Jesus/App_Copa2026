package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import br.uniceub.ads.pdm.app_copa2026.model.PartidaModel;
import br.uniceub.ads.pdm.app_copa2026.pojo.Match;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.KnockoutBracketSetup;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.NeonBracketConnectorView;

public class MataMataActivity extends BaseActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private LanguageManager languageManager;
    private PartidaModel partidaModel;
    private final String BRIGHT_GOLD = "#D4AF37";
    private final HashMap<Integer, MatchViewHolder> bracketMap = new HashMap<>();
    private List<Match> currentMatches;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mata_mata);

        languageManager = LanguageManager.getInstance(this);
        partidaModel = new PartidaModel(this);
        viewPager = findViewById(R.id.vp_bracket_pager);
        tabLayout = findViewById(R.id.tab_bracket_keys);

        setupViewPager();
        setupNavigation();
        updateUI();
        
        loadFromDatabase();
        fetchRealData();
    }

    private void loadFromDatabase() {
        List<Match> matches = partidaModel.listarMatchesParaChaveamento();
        if (matches != null && !matches.isEmpty()) {
            currentMatches = matches;
            runOnUiThread(() -> processTournamentTree(matches));
        }
    }

    private void fetchRealData() {
        MatchRepository repository = new MatchRepository(this);
        repository.fetchAndSyncMatches(new MatchRepository.OnSyncCompleteListener() {
            @Override
            public void onSuccess(List<Match> matches) {
                if (matches != null && !matches.isEmpty()) {
                    currentMatches = matches;
                    runOnUiThread(() -> processTournamentTree(matches));
                }
            }
            @Override
            public void onError(String error) {
                if (currentMatches == null) loadFromDatabase();
            }
        });
    }

    private void setupViewPager() {
        viewPager.setAdapter(new BracketPagerAdapter());
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            Map<String, String> t = languageManager.getTranslations(languageManager.getSelectedLanguage());
            tab.setText(position == 0 ? t.get("chave_a") : t.get("chave_b"));
        }).attach();
    }

    private void updateUI() {
        int langId = languageManager.getSelectedLanguage();
        Map<String, String> t = languageManager.getTranslations(langId);
        if (findViewById(R.id.tv_label_groups) != null) ((TextView)findViewById(R.id.tv_label_groups)).setText(t.get("phase_groups"));
        if (findViewById(R.id.tv_label_knockout) != null) ((TextView)findViewById(R.id.tv_label_knockout)).setText(t.get("phase_knockout"));
        
        if (findViewById(R.id.nav_home_mata) != null) ((TextView) findViewById(R.id.nav_home_mata)).setText(t.get("nav_home"));
        if (findViewById(R.id.nav_matches_mata) != null) ((TextView) findViewById(R.id.nav_matches_mata)).setText(t.get("nav_matches"));
        if (findViewById(R.id.nav_teams_mata) != null) ((TextView) findViewById(R.id.nav_teams_mata)).setText(t.get("teams"));
        if (findViewById(R.id.nav_news_mata) != null) ((TextView) findViewById(R.id.nav_news_mata)).setText(t.get("nav_news"));
        if (findViewById(R.id.nav_profile_mata) != null) ((TextView) findViewById(R.id.nav_profile_mata)).setText(t.get("nav_profile"));
    }

    private void setupNavigation() {
        findViewById(R.id.btn_nav_home_mata).setOnClickListener(v -> finish());
        
        findViewById(R.id.btn_nav_matches_mata).setOnClickListener(v -> {
            startActivity(new Intent(this, PartidasDiaActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.btn_nav_teams_mata).setOnClickListener(v -> {
            startActivity(new Intent(this, TeamListActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.tv_label_groups).setOnClickListener(v -> {
            startActivity(new Intent(this, GruposActivity.class));
            finish();
        });

        findViewById(R.id.btn_nav_news_mata).setOnClickListener(v -> {
            android.widget.Toast.makeText(this, R.string.nav_news, android.widget.Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_mata).setOnClickListener(v -> {
            android.widget.Toast.makeText(this, R.string.nav_profile, android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    public void processTournamentTree(List<Match> matches) {
        if (matches == null) return;

        resetNextPhases();

        for (Match m : matches) {
            MatchViewHolder vh = bracketMap.get(m.matchId);
            if (vh == null) continue;

            String score1 = formatScore(m.homeGoals, m.homePenalties);
            String score2 = formatScore(m.awayGoals, m.awayPenalties);

            setupCardUI(vh, m.homeTeam, m.homeFlag, score1, 
                       m.awayTeam, m.awayFlag, score2, m.status);
            
            if ("FT".equals(m.status) && vh.connector != null) {
                vh.connector.setWinner(vh.isTopConnector, true);
            }
        }

        for (Match m : matches) {
            if ("FT".equals(m.status) && m.nextMatchId != -1) {
                MatchViewHolder nextVh = bracketMap.get(m.nextMatchId);
                if (nextVh != null) {
                    boolean homeWins = m.homeGoals > m.awayGoals || (m.homeGoals == m.awayGoals && m.homePenalties > m.awayPenalties);
                    String winnerSigla = homeWins ? m.homeTeam : m.awayTeam;
                    String winnerFlag = homeWins ? m.homeFlag : m.awayFlag;
                    
                    if (winnerSigla != null && !winnerSigla.isEmpty()) {
                        if (m.nextMatchSlot == 0) {
                            nextVh.tvHome.setText(winnerSigla);
                            updateFlag(nextVh.imgHome, winnerFlag);
                        } else {
                            nextVh.tvAway.setText(winnerSigla);
                            updateFlag(nextVh.imgAway, winnerFlag);
                        }
                    }
                }
            }
        }
    }

    private void resetNextPhases() {
        int[] ids = {301, 302, 303, 304, 305, 306, 307, 308, 401, 402, 403, 404};
        for (int id : ids) {
            MatchViewHolder vh = bracketMap.get(id);
            if (vh != null) {
                vh.tvHome.setText("TBD");
                vh.tvAway.setText("TBD");
                updateFlag(vh.imgHome, null);
                updateFlag(vh.imgAway, null);
                vh.tvScoreHome.setText("-");
                vh.tvScoreAway.setText("-");
                if (vh.connector != null) {
                    vh.connector.setWinner(true, false);
                    vh.connector.setWinner(false, false);
                }
            }
        }
    }

    private String formatScore(int goals, int penalties) {
        if (penalties > 0) return goals + " (" + penalties + ")";
        return String.valueOf(goals);
    }

    private void setupCardUI(MatchViewHolder vh, String t1, String f1, String s1, String t2, String f2, String s2, String status) {
        vh.tvHome.setText(t1 != null && !t1.isEmpty() ? t1 : "TBD");
        vh.tvAway.setText(t2 != null && !t2.isEmpty() ? t2 : "TBD");
        
        boolean hasStatus = status != null && !"TBD".equals(status) && !"NS".equals(status) && !"2".equals(status);
        vh.tvScoreHome.setText(hasStatus ? s1 : "-");
        vh.tvScoreAway.setText(hasStatus ? s2 : "-");
        
        updateFlag(vh.imgHome, f1);
        updateFlag(vh.imgAway, f2);

        vh.tvHome.setTextColor(Color.WHITE); vh.tvHome.setAlpha(1f);
        vh.tvAway.setTextColor(Color.WHITE); vh.tvAway.setAlpha(1f);

        if ("FT".equals(status)) {
            try {
                int g1 = Integer.parseInt(s1.split(" ")[0]);
                int g2 = Integer.parseInt(s2.split(" ")[0]);
                int p1 = 0, p2 = 0;
                if (s1.contains("(")) p1 = Integer.parseInt(s1.substring(s1.indexOf("(")+1, s1.indexOf(")")));
                if (s2.contains("(")) p2 = Integer.parseInt(s2.substring(s2.indexOf("(")+1, s2.indexOf(")")));

                boolean homeWins = g1 > g2 || (g1 == g2 && p1 > p2);
                if (homeWins) {
                    vh.tvHome.setTextColor(Color.parseColor(BRIGHT_GOLD));
                    vh.tvAway.setAlpha(0.6f);
                } else if (g2 > g1 || (g1 == g2 && p2 > p1)) {
                    vh.tvAway.setTextColor(Color.parseColor(BRIGHT_GOLD));
                    vh.tvHome.setAlpha(0.6f);
                }
            } catch (Exception ignored) {}
        }
    }

    private void updateFlag(ImageView img, String flagName) {
        if (img == null) return;
        if (flagName == null || flagName.isEmpty() || flagName.equals("TBD")) {
            img.setVisibility(View.INVISIBLE);
            return;
        }
        int resId = getResources().getIdentifier(flagName, "drawable", getPackageName());
        if (resId != 0) {
            img.setImageResource(resId);
            img.setVisibility(View.VISIBLE);
        } else {
            img.setVisibility(View.INVISIBLE);
        }
    }

    private class BracketPagerAdapter extends RecyclerView.Adapter<BracketPagerAdapter.ViewHolder> {
        @NonNull @Override public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(viewType == 0 ? R.layout.layout_chave_a : R.layout.layout_chave_b, parent, false);
            return new ViewHolder(view);
        }
        @Override public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            initBracketMap(holder.itemView, position);
            updateHeaders(holder.itemView, position);
            if (position == 1) KnockoutBracketSetup.setupRightToLeftConnectors(holder.itemView);
            KnockoutBracketSetup.setupRound32Teams(holder.itemView);
            if (currentMatches != null) processTournamentTree(currentMatches);
        }
        @Override public int getItemCount() { return 2; }
        @Override public int getItemViewType(int position) { return position; }
        class ViewHolder extends RecyclerView.ViewHolder { ViewHolder(View itemView) { super(itemView); } }
    }

    private void updateHeaders(View root, int pos) {
        Map<String, String> t = languageManager.getTranslations(languageManager.getSelectedLanguage());
        if (pos == 0) {
            ((TextView)root.findViewById(R.id.tv_header_r32)).setText(t.get("round_32"));
            ((TextView)root.findViewById(R.id.tv_header_r16)).setText(t.get("round_16"));
            ((TextView)root.findViewById(R.id.tv_header_qf)).setText(t.get("quarters"));
            ((TextView)root.findViewById(R.id.tv_header_sf)).setText(t.get("semis"));
        } else {
            ((TextView)root.findViewById(R.id.tv_header_sf_b)).setText(t.get("semis"));
            ((TextView)root.findViewById(R.id.tv_header_qf_b)).setText(t.get("quarters"));
            ((TextView)root.findViewById(R.id.tv_header_r16_b)).setText(t.get("round_16"));
            ((TextView)root.findViewById(R.id.tv_header_r32_b)).setText(t.get("round_32"));
        }
    }

    private void initBracketMap(View root, int pos) {
        if (pos == 0) { 
            // CHAVE A: 201, 204, 203, 206, 212, 211, 215, 214 -> Destino Oitavas 301-304, 305-308
            bracketMap.put(201, new MatchViewHolder(root, R.id.card_a_1_1, R.id.connector_a_1_1, true));
            bracketMap.put(204, new MatchViewHolder(root, R.id.card_a_1_2, R.id.connector_a_1_1, false));
            bracketMap.put(203, new MatchViewHolder(root, R.id.card_a_1_3, R.id.connector_a_1_2, true));
            bracketMap.put(206, new MatchViewHolder(root, R.id.card_a_1_4, R.id.connector_a_1_2, false));
            
            bracketMap.put(212, new MatchViewHolder(root, R.id.card_a_1_5, R.id.connector_a_1_3, true));
            bracketMap.put(211, new MatchViewHolder(root, R.id.card_a_1_6, R.id.connector_a_1_3, false));
            bracketMap.put(215, new MatchViewHolder(root, R.id.card_a_1_7, R.id.connector_a_1_4, true));
            bracketMap.put(214, new MatchViewHolder(root, R.id.card_a_1_8, R.id.connector_a_1_4, false));
            
            bracketMap.put(301, new MatchViewHolder(root, R.id.card_a_2_1, R.id.connector_a_2_1, true));
            bracketMap.put(302, new MatchViewHolder(root, R.id.card_a_2_2, R.id.connector_a_2_1, false));
            bracketMap.put(305, new MatchViewHolder(root, R.id.card_a_2_3, R.id.connector_a_2_2, true));
            bracketMap.put(307, new MatchViewHolder(root, R.id.card_a_2_4, R.id.connector_a_2_2, false));

            bracketMap.put(401, new MatchViewHolder(root, R.id.card_a_3_1, R.id.connector_a_3_1, true));
            bracketMap.put(403, new MatchViewHolder(root, R.id.card_a_3_2, R.id.connector_a_3_1, false));
        } else { 
            // CHAVE B: 202, 205, 207, 208, 210, 209, 213, 216
            bracketMap.put(202, new MatchViewHolder(root, R.id.card_b_1_1, R.id.connector_b_1_1, true));
            bracketMap.put(205, new MatchViewHolder(root, R.id.card_b_1_2, R.id.connector_b_1_1, false));
            bracketMap.put(207, new MatchViewHolder(root, R.id.card_b_1_3, R.id.connector_b_1_2, true));
            bracketMap.put(208, new MatchViewHolder(root, R.id.card_b_1_4, R.id.connector_b_1_2, false));
            
            bracketMap.put(210, new MatchViewHolder(root, R.id.card_b_1_5, R.id.connector_b_1_3, true));
            bracketMap.put(209, new MatchViewHolder(root, R.id.card_b_1_6, R.id.connector_b_1_3, false));
            bracketMap.put(213, new MatchViewHolder(root, R.id.card_b_1_7, R.id.connector_b_1_4, true));
            bracketMap.put(216, new MatchViewHolder(root, R.id.card_b_1_8, R.id.connector_b_1_4, false));
            
            bracketMap.put(303, new MatchViewHolder(root, R.id.card_b_2_1, R.id.connector_b_2_1, true));
            bracketMap.put(304, new MatchViewHolder(root, R.id.card_b_2_2, R.id.connector_b_2_1, false));
            bracketMap.put(306, new MatchViewHolder(root, R.id.card_b_2_3, R.id.connector_b_2_2, true));
            bracketMap.put(308, new MatchViewHolder(root, R.id.card_b_2_4, R.id.connector_b_2_2, false));

            bracketMap.put(402, new MatchViewHolder(root, R.id.card_b_3_1, R.id.connector_b_3_1, true));
            bracketMap.put(404, new MatchViewHolder(root, R.id.card_b_3_2, R.id.connector_b_3_1, false));
        }
    }

    public static class MatchViewHolder {
        public TextView tvHome, tvAway, tvScoreHome, tvScoreAway;
        public ImageView imgHome, imgAway;
        public NeonBracketConnectorView connector;
        public boolean isTopConnector;

        public MatchViewHolder(View root, int cardId, int connectorId, boolean isTop) {
            this.isTopConnector = isTop;
            View card = root.findViewById(cardId);
            if (card != null) {
                this.tvHome = card.findViewById(R.id.tv_team1);
                this.tvAway = card.findViewById(R.id.tv_team2);
                this.tvScoreHome = card.findViewById(R.id.tv_score1);
                this.tvScoreAway = card.findViewById(R.id.tv_score2);
                this.imgHome = card.findViewById(R.id.img_flag1);
                this.imgAway = card.findViewById(R.id.img_flag2);
            }
            if (connectorId != -1) {
                View conn = root.findViewById(connectorId);
                if (conn instanceof NeonBracketConnectorView) this.connector = (NeonBracketConnectorView) conn;
            }
        }
    }
}
