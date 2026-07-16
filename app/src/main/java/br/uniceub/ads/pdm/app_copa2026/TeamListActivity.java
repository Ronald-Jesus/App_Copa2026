package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.adapter.TeamAdapter;
import br.uniceub.ads.pdm.app_copa2026.pojo.TeamPojo;
import br.uniceub.ads.pdm.app_copa2026.repository.TeamRepository;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;

public class TeamListActivity extends BaseActivity implements TeamAdapter.OnTeamClickListener {

    private RecyclerView rvTeams;
    private TeamAdapter adapter;
    private LinearLayout layoutFilters;
    private List<TeamPojo> allTeams;
    private String currentFilter = "All Teams";
    private final String[] feds = {"All Teams", "CONMEBOL", "UEFA", "CAF", "CONCACAF", "AFC", "OFC"};
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_list);

        rvTeams = findViewById(R.id.rv_teams);
        layoutFilters = findViewById(R.id.layout_filters);
        findViewById(R.id.btn_back_teams).setOnClickListener(v -> finish());
        
        setupBottomNavigation();
        loadData();
        setupFilters();
        setupSwipeDetection();
    }

    private void setupBottomNavigation() {
        findViewById(R.id.btn_nav_home_teams).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
        
        findViewById(R.id.btn_nav_matches_teams).setOnClickListener(v -> {
            startActivity(new Intent(this, PartidasDiaActivity.class));
            finish();
        });

        findViewById(R.id.btn_nav_news_teams).setOnClickListener(v -> {
            Toast.makeText(this, R.string.nav_news, Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_teams).setOnClickListener(v -> {
            Toast.makeText(this, R.string.nav_profile, Toast.LENGTH_SHORT).show();
        });
    }

    private void loadData() {
        allTeams = TeamRepository.getAllTeams(this);
        adapter = new TeamAdapter(allTeams, this);
        rvTeams.setLayoutManager(new LinearLayoutManager(this));
        rvTeams.setAdapter(adapter);
    }

    private void setupFilters() {
        layoutFilters.removeAllViews();
        for (String fed : feds) {
            TextView chip = new TextView(this);
            String label = fed.equals("All Teams") ? getString(R.string.label_all_teams) : fed;
            chip.setText(label);
            chip.setPadding(44, 18, 44, 18);
            chip.setGravity(Gravity.CENTER);
            chip.setTextSize(13);
            chip.setTypeface(null, android.graphics.Typeface.BOLD);
            
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
            lp.setMargins(0, 0, 16, 0);
            chip.setLayoutParams(lp);

            updateChipStyle(chip, fed.equals(currentFilter));

            chip.setOnClickListener(v -> {
                applyFilter(fed);
            });

            layoutFilters.addView(chip);
        }
    }

    private void applyFilter(String fed) {
        currentFilter = fed;
        filterTeams(fed);
        setupFilters(); // Refresh UI to update selected state
        
        // Auto-scroll the filter bar to show the selected chip
        for (int i = 0; i < feds.length; i++) {
            if (feds[i].equals(fed)) {
                final int index = i;
                layoutFilters.post(() -> {
                    View view = layoutFilters.getChildAt(index);
                    View scrollView = findViewById(R.id.scroll_filters);
                    if (view != null && scrollView instanceof android.widget.HorizontalScrollView) {
                        ((android.widget.HorizontalScrollView) scrollView).smoothScrollTo(view.getLeft() - 50, 0);
                    }
                });
                break;
            }
        }
    }

    private void updateChipStyle(TextView chip, boolean isSelected) {
        if (isSelected) {
            chip.setBackgroundResource(R.drawable.bg_language_item_selected);
            chip.setTextColor(Color.WHITE);
        } else {
            chip.setBackgroundResource(R.drawable.bg_home_card);
            chip.setTextColor(Color.parseColor("#8E97A4"));
        }
    }

    private void filterTeams(String fed) {
        if (fed.equals("All Teams")) {
            adapter.updateList(allTeams);
        } else {
            List<TeamPojo> filtered = new ArrayList<>();
            for (TeamPojo t : allTeams) {
                if (t.getFederation().equalsIgnoreCase(fed)) filtered.add(t);
            }
            adapter.updateList(filtered);
        }
        rvTeams.scrollToPosition(0);
    }

    private void setupSwipeDetection() {
        gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                if (Math.abs(velocityX) > Math.abs(velocityY)) { // Horizontal swipe
                    if (e1.getX() - e2.getX() > 100) { // Swipe Left (Next)
                        navigateFilter(1);
                        return true;
                    } else if (e2.getX() - e1.getX() > 100) { // Swipe Right (Previous)
                        navigateFilter(-1);
                        return true;
                    }
                }
                return false;
            }
        });

        rvTeams.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
            @Override
            public boolean onInterceptTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e) {
                gestureDetector.onTouchEvent(e);
                return false;
            }
        });
    }

    private void navigateFilter(int direction) {
        int currentIndex = 0;
        for (int i = 0; i < feds.length; i++) {
            if (feds[i].equals(currentFilter)) {
                currentIndex = i;
                break;
            }
        }

        int nextIndex = currentIndex + direction;
        if (nextIndex >= 0 && nextIndex < feds.length) {
            applyFilter(feds[nextIndex]);
        }
    }

    @Override
    public void onTeamClick(TeamPojo team) {
        Intent intent = new Intent(this, TeamDetailsActivity.class);
        intent.putExtra("COUNTRY_NAME", team.getName());
        startActivity(intent);
    }
}
