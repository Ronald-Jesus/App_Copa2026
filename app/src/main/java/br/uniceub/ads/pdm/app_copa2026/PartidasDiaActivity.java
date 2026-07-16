package br.uniceub.ads.pdm.app_copa2026;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import br.uniceub.ads.pdm.app_copa2026.adapter.DateSelectorAdapter;
import br.uniceub.ads.pdm.app_copa2026.adapter.MatchDayAdapter;
import br.uniceub.ads.pdm.app_copa2026.model.PartidaModel;
import br.uniceub.ads.pdm.app_copa2026.pojo.DateModel;
import br.uniceub.ads.pdm.app_copa2026.pojo.MatchDayItem;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.BaseActivity;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;

public class PartidasDiaActivity extends BaseActivity implements DateSelectorAdapter.OnDateClickListener {

    private RecyclerView rvDateSelector, rvMatchesDay;
    private LanguageManager languageManager;
    private PartidaModel partidaModel;
    private MatchRepository matchRepository;
    private DateSelectorAdapter dateAdapter;
    private MatchDayAdapter matchAdapter;
    private ImageView btnCalendar;
    private TextView tvTitle;
    private String selectedDateStr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partidas_dia);

        languageManager = LanguageManager.getInstance(this);
        partidaModel = new PartidaModel(this);
        matchRepository = new MatchRepository(this);
        
        rvDateSelector = findViewById(R.id.rv_date_selector);
        rvMatchesDay = findViewById(R.id.rv_matches_day);
        btnCalendar = findViewById(R.id.btn_calendar);
        tvTitle = findViewById(R.id.tv_title_matches_day);

        btnCalendar.setOnClickListener(v -> showDatePicker());

        // 1. CORREÇÃO DE FUSO HORÁRIO (BRT)
        SimpleDateFormat sdfBanco = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        sdfBanco.setTimeZone(TimeZone.getTimeZone("America/Sao_Paulo"));
        selectedDateStr = sdfBanco.format(new Date());

        setupDateSelector();
        setupNavigation();
        
        matchAdapter = new MatchDayAdapter(new ArrayList<>());
        rvMatchesDay.setLayoutManager(new LinearLayoutManager(this));
        rvMatchesDay.setAdapter(matchAdapter);

        // Carrega inicial (Offline-First) + Sync API
        loadMatches(selectedDateStr);
        updateUI();
        
        scrollToSelectedDate();
    }

    private void loadMatches(String date) {
        List<MatchDayItem> matches = partidaModel.getPartidasPorData(date);
        matchAdapter.atualizarLista(matches != null ? matches : new ArrayList<>());

        // ATIVAÇÃO DO RETROFIT (API SYNC)
        matchRepository.syncLiveMatches(date, new MatchRepository.OnSyncCompleteListener() {
            @Override
            public void onSuccess(List<br.uniceub.ads.pdm.app_copa2026.pojo.Match> m) {
                runOnUiThread(() -> {
                    List<MatchDayItem> updated = partidaModel.getPartidasPorData(date);
                    matchAdapter.atualizarLista(updated);
                });
            }
            @Override public void onError(String error) {}
        });
    }

    private void setupDateSelector() {
        List<DateModel> dates = new ArrayList<>();
        Locale currentLocale = getCurrentLocale();
        SimpleDateFormat sdfDay = new SimpleDateFormat("EEE", currentLocale);
        SimpleDateFormat sdfFull = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        
        Calendar cal = Calendar.getInstance();
        cal.set(2026, 5, 11); // Início da Copa
        Calendar end = Calendar.getInstance();
        end.set(2026, 6, 19); // Fim da Copa
        
        while (!cal.after(end)) {
            String fullDate = sdfFull.format(cal.getTime());
            String dayName = sdfDay.format(cal.getTime());
            if (!dayName.isEmpty()) {
                dayName = dayName.substring(0, 1).toUpperCase() + dayName.substring(1).replace(".", "");
            }
            dates.add(new DateModel(dayName, String.valueOf(cal.get(Calendar.DAY_OF_MONTH)), fullDate, fullDate.equals(selectedDateStr)));
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }

        dateAdapter = new DateSelectorAdapter(dates, this);
        rvDateSelector.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvDateSelector.setAdapter(dateAdapter);
    }

    private void scrollToSelectedDate() {
        rvDateSelector.post(() -> {
            int pos = dateAdapter.setSelectedDay(selectedDateStr);
            if (pos != -1) {
                rvDateSelector.scrollToPosition(pos);
            }
        });
    }

    @Override
    public void onDateClick(String fullDate) {
        selectedDateStr = fullDate;
        loadMatches(fullDate);
    }

    private void showDatePicker() {
        btnCalendar.setColorFilter(ContextCompat.getColor(this, R.color.fifa_blue));
        final Calendar c = Calendar.getInstance();
        DatePickerDialog dpd = new DatePickerDialog(this, (view, year, month, day) -> {
            Calendar picked = Calendar.getInstance();
            picked.set(year, month, day);
            String fullDate = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(picked.getTime());
            
            dateAdapter.setSelectedDay(fullDate);
            onDateClick(fullDate);
            scrollToSelectedDate();
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        dpd.setOnDismissListener(d -> btnCalendar.setColorFilter(ContextCompat.getColor(this, R.color.fifa_text_secondary)));
        dpd.show();
    }

    private void setupNavigation() {
        findViewById(R.id.btn_nav_home_partidas).setOnClickListener(v -> finish());

        findViewById(R.id.btn_nav_teams_partidas).setOnClickListener(v -> {
            startActivity(new Intent(this, TeamListActivity.class));
            finish();
        });

        findViewById(R.id.btn_nav_news_partidas).setOnClickListener(v -> {
            android.widget.Toast.makeText(this, R.string.nav_news, android.widget.Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_nav_profile_partidas).setOnClickListener(v -> {
            android.widget.Toast.makeText(this, R.string.nav_profile, android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    private void updateUI() {
        int langId = languageManager.getSelectedLanguage();
        Map<String, String> t = languageManager.getTranslations(langId);
        if (tvTitle != null) tvTitle.setText(t.get("matches_day"));
        
        if (findViewById(R.id.nav_home_partidas) != null) ((TextView) findViewById(R.id.nav_home_partidas)).setText(t.get("nav_home"));
        if (findViewById(R.id.nav_matches_partidas) != null) ((TextView) findViewById(R.id.nav_matches_partidas)).setText(t.get("nav_matches"));
        if (findViewById(R.id.nav_teams_partidas) != null) ((TextView) findViewById(R.id.nav_teams_partidas)).setText(t.get("teams"));
        if (findViewById(R.id.nav_news_partidas) != null) ((TextView) findViewById(R.id.nav_news_partidas)).setText(t.get("nav_news"));
        if (findViewById(R.id.nav_profile_partidas) != null) ((TextView) findViewById(R.id.nav_profile_partidas)).setText(t.get("nav_profile"));
    }

    private Locale getCurrentLocale() {
        int langId = languageManager.getSelectedLanguage();
        switch (langId) {
            case 1: return new Locale("pt", "BR");
            case 3: return new Locale("es", "ES");
            case 4: return Locale.FRENCH;
            case 5: return Locale.GERMAN;
            case 7: return new Locale("nl", "NL");
            case 8: return Locale.JAPANESE;
            default: return Locale.ENGLISH;
        }
    }
}