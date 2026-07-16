package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Map;
import java.util.Set;
import br.uniceub.ads.pdm.app_copa2026.adapter.MatchDayAdapter;
import br.uniceub.ads.pdm.app_copa2026.model.PartidaModel;
import br.uniceub.ads.pdm.app_copa2026.pojo.MatchDayItem;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.FavoritesManager;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;

public class FavoritosActivity extends BaseActivity {

    private RecyclerView rvFavorites;
    private FavoritesManager favoritesManager;
    private LanguageManager languageManager;
    private PartidaModel partidaModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoritos);

        favoritesManager = new FavoritesManager(this);
        languageManager = LanguageManager.getInstance(this);
        partidaModel = new PartidaModel(this);
        rvFavorites = findViewById(R.id.rv_favorites);

        findViewById(R.id.btn_back_fav).setOnClickListener(v -> finish());

        setupNavigation();
        updateUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavoritesFromDatabase();
    }

    private void loadFavoritesFromDatabase() {
        Set<String> favorites = favoritesManager.getFavorites();
        
        // Busca real no banco de dados para as seleções favoritadas
        List<MatchDayItem> favoriteMatches = partidaModel.getProximasPartidasPorSelecoes(favorites);

        rvFavorites.setLayoutManager(new LinearLayoutManager(this));
        rvFavorites.setAdapter(new MatchDayAdapter(favoriteMatches));

        if (favoriteMatches.isEmpty()) {
            Toast.makeText(this, "No favorite matches found", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupNavigation() {
        findViewById(R.id.btn_nav_home_fav).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btn_nav_matches_fav).setOnClickListener(v -> {
            Intent intent = new Intent(this, PartidasDiaActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.btn_nav_news_fav).setOnClickListener(v -> {
            Toast.makeText(this, "Opening News...", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_fav).setOnClickListener(v -> {
            Toast.makeText(this, "Opening Profile...", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateUI() {
        int langId = languageManager.getSelectedLanguage();
        Map<String, String> t = languageManager.getTranslations(langId);

        // Tradução do título e Bottom Nav Labels
        TextView tvTitle = findViewById(R.id.tv_fav_title);
        if (tvTitle != null) tvTitle.setText(t.get("favorites"));

        ((TextView) findViewById(R.id.nav_home_fav)).setText(t.get("nav_home"));
        ((TextView) findViewById(R.id.nav_matches_fav)).setText(t.get("nav_matches"));
        ((TextView) findViewById(R.id.nav_news_fav)).setText(t.get("nav_news"));
        ((TextView) findViewById(R.id.nav_profile_fav)).setText(t.get("nav_profile"));
    }
}