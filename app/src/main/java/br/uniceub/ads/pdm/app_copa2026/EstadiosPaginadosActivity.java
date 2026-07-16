package br.uniceub.ads.pdm.app_copa2026;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.adapter.StadiumPagerAdapter;
import br.uniceub.ads.pdm.app_copa2026.repository.StadiumRepository;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;

public class EstadiosPaginadosActivity extends BaseActivity {

    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estadios_paginados);

        viewPager = findViewById(R.id.vp_estadios);
        setupViewPager();
        
        findViewById(R.id.btn_nav_home_stadiums).setOnClickListener(v -> finish());
        
        int startIndex = getIntent().getIntExtra("START_INDEX", 0);
        viewPager.setCurrentItem(startIndex, false);
    }

    private void setupViewPager() {
        try {
            JSONObject root = new JSONObject(StadiumRepository.getEstadiosCopa2026Json());
            JSONArray stadiumsArray = root.getJSONArray("stadiums");
            List<JSONObject> stadiumList = new ArrayList<>();

            for (int i = 0; i < stadiumsArray.length(); i++) {
                stadiumList.add(stadiumsArray.getJSONObject(i));
            }

            StadiumPagerAdapter adapter = new StadiumPagerAdapter(stadiumList);
            viewPager.setAdapter(adapter);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
