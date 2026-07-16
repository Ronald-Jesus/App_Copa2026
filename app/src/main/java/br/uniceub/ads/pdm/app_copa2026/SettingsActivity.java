package br.uniceub.ads.pdm.app_copa2026;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import br.uniceub.ads.pdm.app_copa2026.model.ConfiguracaoModel;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LocaleHelper;

public class SettingsActivity extends BaseActivity {

    private final int[] itemIds = {
            R.id.item_pt, R.id.item_en, R.id.item_es, R.id.item_fr,
            R.id.item_de, R.id.item_ar, R.id.item_nl, R.id.item_ja
    };

    private final int[] checkIds = {
            R.id.check_pt, R.id.check_en, R.id.check_es, R.id.check_fr,
            R.id.check_de, R.id.check_ar, R.id.check_nl, R.id.check_ja
    };

    private final int[] linguaIds = {
            Codificacoes.CodigoLingua.PORTUGUES.getValor(),
            Codificacoes.CodigoLingua.INGLES.getValor(),
            Codificacoes.CodigoLingua.ESPANHOL.getValor(),
            Codificacoes.CodigoLingua.FRANCES.getValor(),
            Codificacoes.CodigoLingua.ALEMAO.getValor(),
            Codificacoes.CodigoLingua.RUSSO.getValor(), // Arabic in this project
            Codificacoes.CodigoLingua.ITALIANO.getValor(), // Dutch in this project
            Codificacoes.CodigoLingua.JAPONES.getValor()
    };

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.toolbar_settings);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        setupLanguageItems();
        highlightCurrentLanguage();
    }

    private void setupLanguageItems() {
        for (int i = 0; i < itemIds.length; i++) {
            final int index = i;
            findViewById(itemIds[i]).setOnClickListener(v -> changeLanguage(linguaIds[index]));
        }
    }

    private void highlightCurrentLanguage() {
        int currentId = LanguageManager.getInstance(this).getSelectedLanguage();
        for (int i = 0; i < linguaIds.length; i++) {
            if (linguaIds[i] == currentId) {
                findViewById(itemIds[i]).setBackgroundResource(R.drawable.bg_language_item_selected);
                findViewById(checkIds[i]).setVisibility(View.VISIBLE);
            } else {
                findViewById(itemIds[i]).setBackground(null);
                findViewById(checkIds[i]).setVisibility(View.GONE);
            }
        }
    }

    private void changeLanguage(int langId) {
        // Save using all methods to ensure consistency
        LanguageManager.getInstance(this).setLanguage(langId);
        new ConfiguracaoModel(this).salvarLinguaSelecionada(langId);
        
        String iso = LocaleHelper.getISOCodeFromId(langId);
        LocaleHelper.setLocale(this, iso);

        // Restart Home to apply changes
        Intent intent = new Intent(this, HomeActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
