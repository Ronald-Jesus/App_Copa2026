package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class DevListaEstadiosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dev_activity_lista_estadios);

        configurarClique(R.id.btn_dev_cidademexico, "mexico_city"); 
        configurarClique(R.id.btn_dev_dallas, "dallas"); 
        configurarClique(R.id.btn_dev_kansas, "kansas_city"); 
    }

    private void configurarClique(int viewId, String stadiumId) {
        if (findViewById(viewId) != null) {
            findViewById(viewId).setOnClickListener(v -> {
                Intent intent = new Intent(this, DetalhaEstadioActivity.class);
                intent.putExtra("ESTADIO_ID", stadiumId);
                startActivity(intent);
            });
        }
    }
}