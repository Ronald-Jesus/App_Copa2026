package br.uniceub.ads.pdm.app_copa2026;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.NumberFormat;
import java.util.Locale;
import br.uniceub.ads.pdm.app_copa2026.repository.StadiumRepository;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;

public class DetalhaEstadioActivity extends BaseActivity {

    private ImageView imgHeader;
    private MapView mapView;
    private TextView txtNome, txtLocal, txtCapacidade, txtAno, txtEstilo, txtFatos, txtPartidas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhe_estadio);

        inicializarViews();

        String stadiumId = getIntent().getStringExtra("ESTADIO_ID");
        if (stadiumId != null) {
            carregarDadosEstadio(stadiumId);
        } else {
            Toast.makeText(this, "Stadium ID not found", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void inicializarViews() {
        imgHeader = findViewById(R.id.img_detalhe_estadio_header);
        mapView = findViewById(R.id.map_stadium_view);
        txtNome = findViewById(R.id.txt_detalhe_nome_estadio);
        txtLocal = findViewById(R.id.txt_detalhe_local_estadio);
        txtCapacidade = findViewById(R.id.txt_detalhe_capacidade_valor);
        txtAno = findViewById(R.id.txt_detalhe_ano_abertura);
        txtEstilo = findViewById(R.id.txt_detalhe_estilo_arq);
        txtFatos = findViewById(R.id.txt_detalhe_fatos_historicos);
        txtPartidas = findViewById(R.id.txt_detalhe_partidas_recebidas);
    }

    private void carregarDadosEstadio(String id) {
        try {
            JSONObject root = new JSONObject(StadiumRepository.getEstadiosCopa2026Json());
            JSONArray stadiums = root.getJSONArray("stadiums");

            for (int i = 0; i < stadiums.length(); i++) {
                JSONObject stadium = stadiums.getJSONObject(i);
                if (stadium.getString("id").equals(id)) {
                    preencherUI(stadium);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error parsing stadium data", Toast.LENGTH_SHORT).show();
        }
    }

    private void preencherUI(JSONObject stadium) throws Exception {
        txtNome.setText(stadium.getString("name"));
        txtLocal.setText(stadium.getString("city") + ", " + stadium.getString("country"));
        txtAno.setText(String.valueOf(stadium.getInt("yearOpened")));
        txtEstilo.setText(stadium.getString("architecturalStyle"));

        int cap = stadium.getInt("capacity");
        txtCapacidade.setText(NumberFormat.getNumberInstance(Locale.US).format(cap));

        // Facts
        JSONArray facts = stadium.getJSONArray("historicalFacts");
        StringBuilder factsSb = new StringBuilder();
        for (int i = 0; i < facts.length(); i++) {
            factsSb.append("• ").append(facts.getString(i));
            if (i < facts.length() - 1) factsSb.append("\n\n");
        }
        txtFatos.setText(factsSb.toString());

        // Matches
        JSONArray matches = stadium.getJSONArray("matchesHosted");
        StringBuilder matchesSb = new StringBuilder();
        for (int i = 0; i < matches.length(); i++) {
            JSONObject match = matches.getJSONObject(i);
            String stage = translateStage(this, match.getString("stage"));
            matchesSb.append("⚽ ").append(match.getString("teams"))
                     .append("\n   ").append(stage)
                     .append(" - ").append(match.getString("displayDate"));
            if (i < matches.length() - 1) matchesSb.append("\n\n");
        }
        txtPartidas.setText(matchesSb.toString());

        // Map
        final double lat = stadium.optDouble("lat", 0);
        final double lng = stadium.optDouble("lng", 0);
        final String mapsUrl = stadium.optString("googleMapsUrl", "");

        mapView.onCreate(null);
        mapView.getMapAsync(googleMap -> {
            LatLng pos = new LatLng(lat, lng);
            googleMap.addMarker(new MarkerOptions().position(pos).title(txtNome.getText().toString()));
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 13f));
            googleMap.getUiSettings().setMapToolbarEnabled(false);
            googleMap.setOnMapClickListener(latLng -> abrirGoogleMaps(mapsUrl));
        });

        int imageResId = getResources().getIdentifier(stadium.getString("id"), "drawable", getPackageName());
        if (imageResId != 0) imgHeader.setImageResource(imageResId);
    }

    private void abrirGoogleMaps(String url) {
        if (url == null || url.isEmpty()) return;
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.setPackage("com.google.android.apps.maps");
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        }
    }

    private String translateStage(Context context, String stage) {
        if (stage == null) return "";
        switch (stage) {
            case "Group Stage": return context.getString(R.string.stage_group);
            case "Round of 32": return context.getString(R.string.stage_r32);
            case "Round of 16": return context.getString(R.string.stage_r16);
            case "Quarterfinal": return context.getString(R.string.stage_qf);
            case "Semifinal": return context.getString(R.string.stage_sf);
            case "Final": return context.getString(R.string.stage_final);
            case "Third Place Match": return context.getString(R.string.stage_third);
            case "Opening Match": return context.getString(R.string.stage_opening);
            default: return stage;
        }
    }
}
