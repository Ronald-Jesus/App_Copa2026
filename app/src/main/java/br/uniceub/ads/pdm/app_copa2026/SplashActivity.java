package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import br.uniceub.ads.pdm.app_copa2026.model.ConfiguracaoModel;

public class SplashActivity extends AppCompatActivity {

    private VideoView videoView;
    private View layoutNormal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        videoView = findViewById(R.id.video_splash);
        layoutNormal = findViewById(R.id.layout_normal_splash);

        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        boolean isFirstRun = prefs.getBoolean("isFirstRun", true);

        if (isFirstRun) {
            playIntroVideo(prefs);
        } else {
            // Splash normal de 2 segundos para quem já abriu o app antes
            layoutNormal.setVisibility(View.VISIBLE);
            videoView.setVisibility(View.GONE);
            new Handler(Looper.getMainLooper()).postDelayed(this::verificarDirecionamento, 2000);
        }
    }

    private void playIntroVideo(SharedPreferences prefs) {
        layoutNormal.setVisibility(View.GONE);
        videoView.setVisibility(View.VISIBLE);

        try {
            // O vídeo deve estar em res/raw com o nome "intro_video.mp4"
            String path = "android.resource://" + getPackageName() + "/raw/intro_video";
            videoView.setVideoURI(Uri.parse(path));

            videoView.setOnPreparedListener(mp -> {
                mp.setLooping(false);
                videoView.start();
            });

            videoView.setOnCompletionListener(mp -> {
                // Marcar que já abriu a primeira vez SOMENTE após terminar o vídeo todo
                prefs.edit().putBoolean("isFirstRun", false).apply();
                verificarDirecionamento();
            });

            videoView.setOnErrorListener((mp, what, extra) -> {
                // Se der erro no vídeo, pula para o app para não travar o usuário
                prefs.edit().putBoolean("isFirstRun", false).apply();
                verificarDirecionamento();
                return true;
            });

            videoView.start();
        } catch (Exception e) {
            verificarDirecionamento();
        }
    }

    private void verificarDirecionamento() {
        ConfiguracaoModel model = new ConfiguracaoModel(this);
        Intent intent;

        if (model.isLinguaDefinida()) {
            int idSalvo = model.getLinguaSelecionada();
            br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager.getInstance(this).setLanguage(idSalvo);
            
            // Go DIRECTLY to HomeActivity to avoid multiple splash screens
            intent = new Intent(SplashActivity.this, HomeActivity.class);
        } else {
            intent = new Intent(SplashActivity.this, SelecionarLinguaActivity.class);
        }

        startActivity(intent);
        finish();
    }
}
