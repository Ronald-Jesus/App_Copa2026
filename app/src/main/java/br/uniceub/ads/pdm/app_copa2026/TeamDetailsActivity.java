package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import br.uniceub.ads.pdm.app_copa2026.adapter.PlayerAdapter;
import br.uniceub.ads.pdm.app_copa2026.pojo.PlayerPojo;
import br.uniceub.ads.pdm.app_copa2026.pojo.TeamPojo;
import br.uniceub.ads.pdm.app_copa2026.repository.TeamRepository;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;

public class TeamDetailsActivity extends BaseActivity {

    private ImageView imgFlag;
    private TextView tvCountry, tvRank, tvCoach, tvCaptain, tvAppearances, tvBestResult;
    private TabLayout tabPositions;
    private RecyclerView rvSquad;
    private PlayerAdapter adapter;
    private TeamPojo currentTeam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_details);

        initViews();
        
        String countryName = getIntent().getStringExtra("COUNTRY_NAME");
        if (countryName != null) {
            currentTeam = TeamRepository.getTeamByName(this, countryName);
            if (currentTeam != null) {
                bindTeamData();
            }
        }

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        findViewById(R.id.btn_nav_home_details).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btn_nav_teams_details).setOnClickListener(v -> finish());

        findViewById(R.id.btn_nav_matches_details).setOnClickListener(v -> {
            startActivity(new Intent(this, PartidasDiaActivity.class));
            finish();
        });

        findViewById(R.id.btn_nav_news_details).setOnClickListener(v -> {
            Toast.makeText(this, R.string.nav_news, Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_details).setOnClickListener(v -> {
            Toast.makeText(this, R.string.nav_profile, Toast.LENGTH_SHORT).show();
        });
    }

    private void initViews() {
        imgFlag = findViewById(R.id.img_details_flag);
        tvCountry = findViewById(R.id.tv_details_country_name);
        tvRank = findViewById(R.id.tv_details_rank);
        tvCoach = findViewById(R.id.tv_details_coach);
        tvCaptain = findViewById(R.id.tv_details_captain);
        tvAppearances = findViewById(R.id.tv_details_appearances);
        tvBestResult = findViewById(R.id.tv_details_best_result);
        tabPositions = findViewById(R.id.tab_squad_positions);
        rvSquad = findViewById(R.id.rv_squad);
    }

    private void bindTeamData() {
        tvCountry.setText(currentTeam.getName());
        tvRank.setText(currentTeam.getRank());
        tvCoach.setText(currentTeam.getCoachName());
        tvCaptain.setText(currentTeam.getCaptainName());
        tvAppearances.setText(String.valueOf(currentTeam.getAppearances()));
        tvBestResult.setText(currentTeam.getBestResult());

        int flagRes = getResources().getIdentifier(currentTeam.getFlag(), "drawable", getPackageName());
        if (flagRes != 0) {
            imgFlag.setImageResource(flagRes);
        } else {
            imgFlag.setImageResource(R.drawable.ic_logo_2);
        }

        setupSquad();
    }

    private void setupSquad() {
        setupTabs();
        adapter = new PlayerAdapter(new ArrayList<>());
        rvSquad.setLayoutManager(new LinearLayoutManager(this));
        rvSquad.setAdapter(adapter);

        filterSquad("GK"); // Initial filter
        
        tabPositions.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getText() != null) {
                    filterSquad(tab.getText().toString());
                }
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupTabs() {
        tabPositions.removeAllTabs();
        tabPositions.addTab(tabPositions.newTab().setText("GK"));
        tabPositions.addTab(tabPositions.newTab().setText("DF"));
        tabPositions.addTab(tabPositions.newTab().setText("MF"));
        tabPositions.addTab(tabPositions.newTab().setText("FW"));
    }

    private void filterSquad(String pos) {
        List<PlayerPojo> filtered = new ArrayList<>();
        if (currentTeam.getSquad() != null) {
            for (PlayerPojo p : currentTeam.getSquad()) {
                if (p.getPosition().equalsIgnoreCase(pos)) {
                    filtered.add(p);
                }
            }
        }
        adapter.updateList(filtered);
    }
}
