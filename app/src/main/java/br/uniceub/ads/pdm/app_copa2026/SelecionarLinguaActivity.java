package br.uniceub.ads.pdm.app_copa2026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

import br.uniceub.ads.pdm.app_copa2026.model.ConfiguracaoModel;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes;

public class SelecionarLinguaActivity extends AppCompatActivity {

    private ConfiguracaoModel configuracaoModel;
    private int linguaSelecionadaId = -1;
    private TextView tvWelcome, tvSubtitle;

    // Dicionário de traduções reativas
    private final Map<Integer, String[]> traducoes = new HashMap<>();

    // IDs dos componentes da lista
    private final int[] itemIds = {
            R.id.item_pt, R.id.item_en, R.id.item_es, R.id.item_fr,
            R.id.item_de, R.id.item_ru, R.id.item_it, R.id.item_jp
    };

    private final int[] checkIds = {
            R.id.check_pt, R.id.check_en, R.id.check_es, R.id.check_fr,
            R.id.check_de, R.id.check_ru, R.id.check_it, R.id.check_jp
    };

    private final int[] arrowIds = {
            R.id.arrow_pt, R.id.arrow_en, R.id.arrow_es, R.id.arrow_fr,
            R.id.arrow_de, R.id.arrow_ru, R.id.arrow_it, R.id.arrow_jp
    };

    private final int[] linguaIds = {
            Codificacoes.CodigoLingua.PORTUGUES.getValor(),
            Codificacoes.CodigoLingua.INGLES.getValor(),
            Codificacoes.CodigoLingua.ESPANHOL.getValor(),
            Codificacoes.CodigoLingua.FRANCES.getValor(),
            Codificacoes.CodigoLingua.ALEMAO.getValor(),
            Codificacoes.CodigoLingua.RUSSO.getValor(),
            Codificacoes.CodigoLingua.ITALIANO.getValor(),
            Codificacoes.CodigoLingua.JAPONES.getValor()
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selecionar_lingua);

        configuracaoModel = new ConfiguracaoModel(this);
        tvWelcome = findViewById(R.id.tv_welcome);
        tvSubtitle = findViewById(R.id.tv_subtitle);

        inicializarTraducoes();
        setupLanguageItems();

        findViewById(R.id.btn_continue).setOnClickListener(v -> {
            if (linguaSelecionadaId != -1) {
                prosseguir();
            } else {
                Toast.makeText(this, "Please select a language", Toast.LENGTH_SHORT).show();
            }
        });

        // Seleção inicial padrão: Inglês
        View englishItem = findViewById(R.id.item_en);
        selectLanguage(Codificacoes.CodigoLingua.INGLES.getValor(), englishItem);
    }

    private void inicializarTraducoes() {
        // [0] Welcome, [1] Subtitle
        traducoes.put(Codificacoes.CodigoLingua.PORTUGUES.getValor(), new String[]{
                "Bem-vindo", "Você pode alterar isso depois nas configurações"
        });
        traducoes.put(Codificacoes.CodigoLingua.INGLES.getValor(), new String[]{
                "Welcome", "You can change this later in settings"
        });
        traducoes.put(Codificacoes.CodigoLingua.ESPANHOL.getValor(), new String[]{
                "Bienvenido", "Puedes cambiar esto más tarde en la configuración"
        });
        traducoes.put(Codificacoes.CodigoLingua.FRANCES.getValor(), new String[]{
                "Bienvenue", "Vous pourrez changer cela plus tard"
        });
        traducoes.put(Codificacoes.CodigoLingua.ALEMAO.getValor(), new String[]{
                "Willkommen", "Einstellung später änderbar"
        });
        traducoes.put(Codificacoes.CodigoLingua.RUSSO.getValor(), new String[]{
                "مرحباً يا مشجع!", "يمكنك تغيير هذا لاحقًا في الإعدادات"
        });
        traducoes.put(Codificacoes.CodigoLingua.ITALIANO.getValor(), new String[]{
                "Hallo, Fan!", "Je kunt dit later wijzigen in de instellingen"
        });
        traducoes.put(Codificacoes.CodigoLingua.JAPONES.getValor(), new String[]{
                "ようこそ", "設定で後で変更できます"
        });
    }

    private void setupLanguageItems() {
        for (int i = 0; i < itemIds.length; i++) {
            final int index = i;
            findViewById(itemIds[i]).setOnClickListener(v -> 
                selectLanguage(linguaIds[index], v)
            );
        }
    }

    private void selectLanguage(int id, View itemView) {
        this.linguaSelecionadaId = id;
        resetItemsVisual();

        // Destaque visual
        itemView.setBackgroundResource(R.drawable.bg_language_item_selected);

        // Atualização Reativa da Interface (i18n)
        String[] textos = traducoes.get(id);
        if (textos != null) {
            tvWelcome.setText(textos[0]);
            tvSubtitle.setText(textos[1]);
        }

        // Toggle Checkmark/Seta
        for (int i = 0; i < linguaIds.length; i++) {
            if (linguaIds[i] == id) {
                findViewById(checkIds[i]).setVisibility(View.VISIBLE);
                findViewById(arrowIds[i]).setVisibility(View.GONE);
                break;
            }
        }
    }

    private void resetItemsVisual() {
        for (int i = 0; i < itemIds.length; i++) {
            findViewById(itemIds[i]).setBackground(null);
            findViewById(checkIds[i]).setVisibility(View.GONE);
            findViewById(arrowIds[i]).setVisibility(View.VISIBLE);
        }
    }

    private void prosseguir() {
        configuracaoModel.salvarLinguaSelecionada(linguaSelecionadaId);
        br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager.getInstance(this).setLanguage(linguaSelecionadaId);
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }
}