package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.adapter.StadiumListAdapter;
import br.uniceub.ads.pdm.app_copa2026.repository.StadiumRepository;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;

public class ListaEstadiosActivity extends BaseActivity implements StadiumListAdapter.OnStadiumClickListener {

    private RecyclerView rvStadiums;
    private List<JSONObject> stadiumList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_estadios_real);

        rvStadiums = findViewById(R.id.rv_stadiums_list);
        findViewById(R.id.btn_back_stadiums).setOnClickListener(v -> finish());
        findViewById(R.id.btn_nav_home_list).setOnClickListener(v -> finish());

        loadStadiums();
    }

    private void loadStadiums() {
        try {
            JSONObject root = new JSONObject(StadiumRepository.getEstadiosCopa2026Json());
            JSONArray stadiumsArray = root.getJSONArray("stadiums");
            stadiumList = new ArrayList<>();

            for (int i = 0; i < stadiumsArray.length(); i++) {
                stadiumList.add(stadiumsArray.getJSONObject(i));
            }

            StadiumListAdapter adapter = new StadiumListAdapter(this, stadiumList, this);
            rvStadiums.setLayoutManager(new LinearLayoutManager(this));
            rvStadiums.setAdapter(adapter);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onStadiumClick(int position) {
        Intent intent = new Intent(this, EstadiosPaginadosActivity.class);
        intent.putExtra("START_INDEX", position);
        startActivity(intent);
    }
}
