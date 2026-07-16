package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LocaleHelper;

public class HomeActivity extends BaseActivity {

    private LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        languageManager = LanguageManager.getInstance(this);
        updateUI();
        findViewById(R.id.card_matches_day).setOnClickListener(v -> {
            startActivity(new Intent(this, PartidasDiaActivity.class));
        });

        setupNavigation();
        setupDashboard();
    }

    private void setupDashboard() {
        findViewById(R.id.card_stadiums).setOnClickListener(v -> {
            Intent intent = new Intent(this, ListaEstadiosActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.card_groups).setOnClickListener(v -> {
            Intent intent = new Intent(this, GruposActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
        });

        findViewById(R.id.card_knockout).setOnClickListener(v -> {
            Intent intent = new Intent(this, MataMataActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateUI();
    }

    private void setupNavigation() {
        // Como estamos na HomeActivity, o botão Home já nasce azul no XML.
        // Se clicarmos nos outros, iríamos para novas telas onde ELES seriam azuis.
        
        findViewById(R.id.btn_nav_home).setOnClickListener(v -> {
            // Já estamos na Home
        });

        findViewById(R.id.btn_nav_matches).setOnClickListener(v -> {
            Intent intent = new Intent(this, PartidasDiaActivity.class);
            startActivity(intent);
            overridePendingTransition(0, 0);
        });

        findViewById(R.id.btn_nav_teams).setOnClickListener(v -> {
            startActivity(new Intent(this, TeamListActivity.class));
            overridePendingTransition(0, 0);
        });

        findViewById(R.id.card_teams).setOnClickListener(v -> {
            startActivity(new Intent(this, TeamListActivity.class));
        });

        findViewById(R.id.card_favorites).setOnClickListener(v -> {
            startActivity(new Intent(this, FavoritosActivity.class));
        });

        findViewById(R.id.btn_nav_news).setOnClickListener(v -> {
            Toast.makeText(this, "Opening News...", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile).setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });

        // Configurando o novo botão de Settings se ele existir no layout
        android.view.View btnSettings = findViewById(R.id.card_settings);
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                startActivity(new Intent(this, SettingsActivity.class));
            });
        }
    }

    private void updateUI() {
        int langId = languageManager.getSelectedLanguage();
        Map<String, String> t = languageManager.getTranslations(langId);

        // Header
        String welcome = (langId == 1) ? "Olá, Fan!" : 
                         (langId == 3) ? "¡Hola, Fan!" : "Hello, Fan!";
        ((TextView) findViewById(R.id.tv_hello)).setText(welcome);

        // Bottom Nav Labels
        ((TextView) findViewById(R.id.nav_home)).setText(t.get("nav_home"));
        ((TextView) findViewById(R.id.nav_matches)).setText(t.get("nav_matches"));
        ((TextView) findViewById(R.id.nav_teams)).setText(t.get("teams"));
        ((TextView) findViewById(R.id.nav_news)).setText(t.get("nav_news"));
        ((TextView) findViewById(R.id.nav_profile)).setText(t.get("nav_profile"));
    }
}