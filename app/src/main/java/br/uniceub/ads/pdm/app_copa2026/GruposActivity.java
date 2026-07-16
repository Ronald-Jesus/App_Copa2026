package br.uniceub.ads.pdm.app_copa2026;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Map;
import br.uniceub.ads.pdm.app_copa2026.model.GrupoSelecaoModel;
import br.uniceub.ads.pdm.app_copa2026.model.PartidaModel;
import br.uniceub.ads.pdm.app_copa2026.pojo.GrupoSelecaoPojo;
import br.uniceub.ads.pdm.app_copa2026.pojo.PartidaPojo;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;

public class GruposActivity extends BaseActivity {

    private int currentGroupIndex = 0;
    private final String[] groups = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};
    
    private TextView tvGroupName, tvStandingsTitle;
    private LinearLayout matchesContainer, standingsContainer, matchesWrapper;
    private ImageView imgExpandCollapse;
    private LanguageManager languageManager;
    private GrupoSelecaoModel grupoSelecaoModel;
    private PartidaModel partidaModel;
    private boolean isExpanded = true;
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grupos);

        languageManager = LanguageManager.getInstance(this);
        grupoSelecaoModel = new GrupoSelecaoModel(this);
        partidaModel = new PartidaModel(this);
        
        tvGroupName = findViewById(R.id.tv_group_name);
        tvStandingsTitle = findViewById(R.id.tv_standings_title);
        matchesContainer = findViewById(R.id.matches_container);
        standingsContainer = findViewById(R.id.standings_container);
        matchesWrapper = findViewById(R.id.matches_wrapper);
        imgExpandCollapse = findViewById(R.id.img_expand_collapse);
        
        findViewById(R.id.btn_next_group).setOnClickListener(v -> handleNextClick());
        
        setupNavigation();
        setupExpandCollapse();
        setupSwipeNavigation();
        updateGroupUI();
        animateStepper();
    }

    private void setupSwipeNavigation() {
        gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            private static final int SWIPE_THRESHOLD = 80;
            private static final int SWIPE_VELOCITY_THRESHOLD = 80;

            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                if (e1 == null || e2 == null) return false;
                float diffX = e2.getX() - e1.getX();
                float diffY = e2.getY() - e1.getY();
                
                if (Math.abs(diffX) > Math.abs(diffY)) {
                    if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                        if (diffX > 0) {
                            onSwipeRight();
                        } else {
                            onSwipeLeft();
                        }
                        return true;
                    }
                }
                return false;
            }
        });

        View scrollView = findViewById(R.id.scroll_view_grupos);
        if (scrollView != null) {
            scrollView.setOnTouchListener((v, event) -> {
                gestureDetector.onTouchEvent(event);
                return false; 
            });
        }
    }

    private void onSwipeLeft() {
        if (currentGroupIndex < 11) {
            currentGroupIndex++;
            updateGroupUI();
            animateSlide(true);
        }
    }

    private void onSwipeRight() {
        if (currentGroupIndex > 0) {
            currentGroupIndex--;
            updateGroupUI();
            animateSlide(false);
        }
    }

    private void animateSlide(boolean isNext) {
        View mainCard = (View) matchesWrapper.getParent();
        if (mainCard == null) return;

        float start = isNext ? 300f : -300f;
        ObjectAnimator animator = ObjectAnimator.ofFloat(mainCard, "translationX", start, 0f);
        animator.setDuration(300);
        animator.start();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return gestureDetector.onTouchEvent(event) || super.onTouchEvent(event);
    }

    private void animateStepper() {
        View activeDot = findViewById(R.id.dot_active);
        View progressLine = findViewById(R.id.line_progress);
        if (activeDot == null || progressLine == null) return;

        activeDot.setScaleX(1f); activeDot.setScaleY(1f);
        ObjectAnimator pulse = ObjectAnimator.ofPropertyValuesHolder(
                activeDot,
                PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.25f),
                PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.25f)
        );
        pulse.setDuration(1000);
        pulse.setRepeatCount(ObjectAnimator.INFINITE);
        pulse.setRepeatMode(ObjectAnimator.REVERSE);
        pulse.start();

        int targetWidth = (int) (80 * getResources().getDisplayMetrics().density);
        ValueAnimator lineAnimator = ValueAnimator.ofInt(0, targetWidth);
        lineAnimator.setDuration(1500);
        lineAnimator.addUpdateListener(animation -> {
            progressLine.getLayoutParams().width = (int) animation.getAnimatedValue();
            progressLine.requestLayout();
        });
        lineAnimator.start();
    }

    private void setupNavigation() {
        findViewById(R.id.btn_nav_home_grupos).setOnClickListener(v -> finish());

        findViewById(R.id.btn_nav_matches_grupos).setOnClickListener(v -> {
            startActivity(new Intent(this, PartidasDiaActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.btn_nav_teams_grupos).setOnClickListener(v -> {
            startActivity(new Intent(this, TeamListActivity.class));
            overridePendingTransition(0, 0);
            finish();
        });

        findViewById(R.id.btn_nav_news_grupos).setOnClickListener(v -> {
             android.widget.Toast.makeText(this, R.string.nav_news, android.widget.Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_grupos).setOnClickListener(v -> {
             android.widget.Toast.makeText(this, R.string.nav_profile, android.widget.Toast.LENGTH_SHORT).show();
        });

        // Toggle para ir ao Mata-mata (CORREÇÃO: ID tv_label_knockout_toggle)
        findViewById(R.id.tv_label_knockout_toggle).setOnClickListener(v -> {
            Intent intent = new Intent(this, MataMataActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
            finish();
        });
    }

    private void setupExpandCollapse() {
        View header = findViewById(R.id.layout_group_header);
        header.setOnClickListener(v -> {
            isExpanded = !isExpanded;
            if (isExpanded) {
                matchesContainer.setVisibility(View.VISIBLE);
                imgExpandCollapse.setRotation(0);
            } else {
                matchesContainer.setVisibility(View.GONE);
                imgExpandCollapse.setRotation(180);
            }
        });
    }

    private void handleNextClick() {
        if (currentGroupIndex < 11) {
            currentGroupIndex++;
            updateGroupUI();
            animateSlide(true);
        } else {
            Intent intent = new Intent(this, MataMataActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
        }
    }

    private void updateGroupUI() {
        String letter = groups[currentGroupIndex];
        int idGrupo = currentGroupIndex + 1;
        Map<String, String> t = languageManager.getTranslations(languageManager.getSelectedLanguage());

        if (tvGroupName != null) tvGroupName.setText(t.get("group_title") + " " + letter);
        if (tvStandingsTitle != null) tvStandingsTitle.setText(String.format(t.get("standings_title"), letter));
        
        TextView btnText = findViewById(R.id.btn_next_group);
        if (btnText != null) {
            if (currentGroupIndex < 11) {
                String nextLetter = groups[currentGroupIndex + 1];
                btnText.setText(t.get("next_button") + " " + t.get("group_title") + " " + nextLetter);
            } else {
                btnText.setText(t.get("next_button") + " " + t.get("knockout"));
            }
        }

        // Stepper
        ((TextView)findViewById(R.id.tv_step_groups)).setText(t.get("phase_groups"));
        ((TextView)findViewById(R.id.tv_step_knockout)).setText(t.get("phase_knockout"));
        ((TextView)findViewById(R.id.tv_step_final)).setText(t.get("phase_final"));

        // Toggle labels
        ((TextView)findViewById(R.id.tv_label_groups_toggle)).setText(t.get("phase_groups"));
        ((TextView)findViewById(R.id.tv_label_knockout_toggle)).setText(t.get("phase_knockout"));

        // Table Headers
        ((TextView)findViewById(R.id.tv_col_team)).setText(t.get("col_team"));
        ((TextView)findViewById(R.id.tv_col_p)).setText(t.get("col_p"));
        ((TextView)findViewById(R.id.tv_col_w)).setText(t.get("col_w"));
        ((TextView)findViewById(R.id.tv_col_d)).setText(t.get("col_d"));
        ((TextView)findViewById(R.id.tv_col_l)).setText(t.get("col_l"));
        ((TextView)findViewById(R.id.tv_col_gd)).setText(t.get("col_gd"));
        ((TextView)findViewById(R.id.tv_col_pts)).setText(t.get("col_pts"));

        // Bottom Nav
        ((TextView)findViewById(R.id.nav_home_grupos)).setText(t.get("nav_home"));
        ((TextView)findViewById(R.id.nav_matches_grupos)).setText(t.get("nav_matches"));
        ((TextView)findViewById(R.id.nav_teams_grupos)).setText(t.get("teams"));
        ((TextView)findViewById(R.id.nav_news_grupos)).setText(t.get("nav_news"));
        ((TextView)findViewById(R.id.nav_profile_grupos)).setText(t.get("nav_profile"));

        loadGroupData(idGrupo);
    }

    private void loadGroupData(int idGrupo) {
        if (matchesContainer == null || standingsContainer == null) return;
        
        matchesContainer.removeAllViews();
        standingsContainer.removeAllViews();

        List<PartidaPojo> partidas = partidaModel.listarPartidasPorGrupo(idGrupo);
        for (int i = 0; i < partidas.size(); i++) {
            PartidaPojo p = partidas.get(i);
            matchesContainer.addView(createMatchRow(p.getNomeSelecao1(), p.getEscudoSelecao1(), 
                                                  p.getNomeSelecao2(), p.getEscudoSelecao2(), 
                                                  p.getGolsSelecao1(), p.getGolsSelecao2()));
            
            if (i < partidas.size() - 1) {
                View divider = new View(this);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT, dpToPx(1));
                lp.setMargins(dpToPx(12), 0, dpToPx(12), 0);
                divider.setLayoutParams(lp);
                divider.setBackgroundColor(Color.parseColor("#1AFFFFFF"));
                matchesContainer.addView(divider);
            }
        }

        List<GrupoSelecaoPojo> standings = grupoSelecaoModel.listarClassificacaoPorGrupo(idGrupo);
        int pos = 1;
        for (GrupoSelecaoPojo s : standings) {
            standingsContainer.addView(createStandingRow(pos++, s.getNomeSelecao(), 
                    String.valueOf(s.getJogos()), String.valueOf(s.getVitorias()), 
                    String.valueOf(s.getEmpates()), String.valueOf(s.getDerrotas()), 
                    String.valueOf(s.getSaldoGols()), String.valueOf(s.getPontos())));
        }
    }

    private View createMatchRow(String teamA, String escudoA, String teamB, String escudoB, int goalsA, int goalsB) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dpToPx(10), 0, dpToPx(10));
        row.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout leftSide = new LinearLayout(this);
        leftSide.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.2f));
        leftSide.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);

        ImageView imgA = new ImageView(this);
        int resIdA = getResources().getIdentifier(escudoA, "drawable", getPackageName());
        imgA.setImageResource(resIdA != 0 ? resIdA : android.R.drawable.ic_menu_help);
        imgA.setLayoutParams(new LinearLayout.LayoutParams(dpToPx(24), dpToPx(24)));
        
        TextView tvA = new TextView(this);
        tvA.setText(teamA);
        tvA.setTextColor(Color.WHITE);
        tvA.setTextSize(11); 
        tvA.setMaxLines(2);
        tvA.setEllipsize(TextUtils.TruncateAt.END);
        tvA.setPadding(dpToPx(8), 0, 0, 0);
        leftSide.addView(imgA);
        leftSide.addView(tvA);

        LinearLayout scoreCenter = new LinearLayout(this);
        scoreCenter.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 0.9f));
        scoreCenter.setGravity(Gravity.CENTER);

        TextView box1 = createScoreBox(String.valueOf(goalsA));
        TextView hyphen = new TextView(this);
        hyphen.setText(" - ");
        hyphen.setTextColor(Color.WHITE);
        TextView box2 = createScoreBox(String.valueOf(goalsB));

        scoreCenter.addView(box1);
        scoreCenter.addView(hyphen);
        scoreCenter.addView(box2);

        LinearLayout rightSide = new LinearLayout(this);
        rightSide.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.2f));
        rightSide.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);

        TextView tvB = new TextView(this);
        tvB.setText(teamB);
        tvB.setTextColor(Color.WHITE);
        tvB.setTextSize(11);
        tvB.setMaxLines(2);
        tvB.setEllipsize(TextUtils.TruncateAt.END);
        tvB.setGravity(Gravity.END);
        tvB.setPadding(0, 0, dpToPx(8), 0);

        ImageView imgB = new ImageView(this);
        int resIdB = getResources().getIdentifier(escudoB, "drawable", getPackageName());
        imgB.setImageResource(resIdB != 0 ? resIdB : android.R.drawable.ic_menu_help);
        imgB.setLayoutParams(new LinearLayout.LayoutParams(dpToPx(24), dpToPx(24)));

        rightSide.addView(tvB);
        rightSide.addView(imgB);

        row.addView(leftSide);
        row.addView(scoreCenter);
        row.addView(rightSide);
        return row;
    }

    private TextView createScoreBox(String score) {
        TextView tv = new TextView(this);
        tv.setText(score);
        tv.setTextColor(Color.WHITE);
        tv.setGravity(Gravity.CENTER);
        tv.setBackgroundResource(R.drawable.bg_score_box);
        tv.setMinWidth(dpToPx(30));
        tv.setPadding(dpToPx(6), dpToPx(4), dpToPx(6), dpToPx(4));
        tv.setTypeface(null, Typeface.BOLD);
        return tv;
    }

    private View createStandingRow(int pos, String team, String p, String w, String d, String l, String gd, String pts) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(dpToPx(8), dpToPx(12), dpToPx(8), dpToPx(12));
        row.setGravity(Gravity.CENTER_VERTICAL);

        if (pos == 1) row.setBackgroundColor(Color.parseColor("#33D4AF37"));
        else if (pos == 2) row.setBackgroundColor(Color.parseColor("#22FFFFFF"));

        TextView tvTeam = new TextView(this);
        tvTeam.setText(pos + ". " + team);
        tvTeam.setTextColor(Color.WHITE);
        tvTeam.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 3f));

        row.addView(tvTeam);
        row.addView(createTableStat(p, 1f, false));
        row.addView(createTableStat(w, 1f, false));
        row.addView(createTableStat(d, 1f, false));
        row.addView(createTableStat(l, 1f, false));
        row.addView(createTableStat(gd, 1.2f, false));
        row.addView(createTableStat(pts, 1f, true));

        return row;
    }

    private TextView createTableStat(String text, float weight, boolean bold) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.WHITE);
        tv.setGravity(Gravity.CENTER);
        tv.setLayoutParams(new LinearLayout.LayoutParams(0, -2, weight));
        if (bold) tv.setTypeface(null, Typeface.BOLD);
        return tv;
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round((float) dp * density);
    }
}