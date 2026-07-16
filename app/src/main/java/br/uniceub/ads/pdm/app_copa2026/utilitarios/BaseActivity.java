package br.uniceub.ads.pdm.app_copa2026.utilitarios;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Base Activity that handles dynamic language switching via LocaleHelper.
 */
public class BaseActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        // Now using our more robust LocaleHelper for global language support
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }
}
