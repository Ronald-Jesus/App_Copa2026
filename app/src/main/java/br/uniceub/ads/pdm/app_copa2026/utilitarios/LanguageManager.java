package br.uniceub.ads.pdm.app_copa2026.utilitarios;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

public class LanguageManager {
    private static final String PREF_NAME = "LanguagePrefs";
    private static final String KEY_LANG = "selected_lang";
    private static LanguageManager instance;
    private final SharedPreferences prefs;

    private LanguageManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized LanguageManager getInstance(Context context) {
        if (instance == null) instance = new LanguageManager(context);
        return instance;
    }

    public void setLanguage(int langId) {
        prefs.edit().putInt(KEY_LANG, langId).apply();
    }

    public int getSelectedLanguage() {
        return prefs.getInt(KEY_LANG, 1); // Default to Portuguese (ID 1)
    }

    public Map<String, String> getTranslations(int langId) {
        Map<String, String> map = new HashMap<>();
        if (langId == 1) { // Português
            setPT(map);
        } else if (langId == 3) { // Español
            setES(map);
        } else if (langId == 4) { // Français
            setFR(map);
        } else if (langId == 5) { // Deutsch
            setDE(map);
        } else if (langId == 6) { // العربية (Árabe)
            setAR(map);
        } else if (langId == 7) { // Nederlands (Holandês)
            setNL(map);
        } else if (langId == 8) { // 日本語 (Japonês)
            setJP(map);
        } else { // English (ID 2)
            setEN(map);
        }

        // Chaves Comuns de Mata-mata (Knockout)
        map.put("knockout_title", langId == 1 ? "Mata-mata" : (langId == 4 ? "Phase finale" : (langId == 3 ? "Fase Final" : "Knockout Stage")));
        map.put("chave_a", langId == 1 ? "Chave A" : (langId == 4 ? "Tableau A" : (langId == 3 ? "Llave A" : "Bracket A")));
        map.put("chave_b", langId == 1 ? "Chave B" : (langId == 4 ? "Tableau B" : (langId == 3 ? "Llave B" : "Bracket B")));
        
        map.put("round_32", langId == 1 ? "Segundas do Final" : (langId == 4 ? "32èmes de finale" : (langId == 3 ? "2ª Fase" : "Round of 32")));
        map.put("round_16", langId == 1 ? "Oitavas de Final" : (langId == 4 ? "8èmes de finale" : (langId == 3 ? "Octavos" : "Round of 16")));
        map.put("quarters", langId == 1 ? "Quartas de Final" : (langId == 4 ? "Quarts de finale" : (langId == 3 ? "Cuartos" : "Quarter-finals")));
        map.put("semis", langId == 1 ? "Semifinal" : (langId == 4 ? "Demi-finale" : (langId == 3 ? "Semifinal" : "Semi-finals")));
        map.put("final", langId == 1 ? "Final" : (langId == 4 ? "Finale" : (langId == 3 ? "Final" : "Final")));

        // Status Translations
        map.put("status_live", langId == 1 ? "AO VIVO" : (langId == 3 ? "EN VIVO" : (langId == 4 ? "EN DIRECT" : "LIVE")));
        map.put("status_finished", langId == 1 ? "ENCERRADO" : (langId == 3 ? "FINALIZADO" : (langId == 4 ? "TERMINÉ" : "FINISHED")));
        map.put("status_upcoming", langId == 1 ? "EM BREVE" : (langId == 3 ? "PRÓXIMO" : (langId == 4 ? "À VENIR" : "UPCOMING")));
        map.put("label_kickoff", langId == 1 ? "Início" : (langId == 3 ? "Inicio" : (langId == 4 ? "Coup d'envoi" : "Kick-off")));
        map.put("label_stadium", langId == 1 ? "Estádio" : (langId == 3 ? "Estadio" : (langId == 4 ? "Stade" : "Stadium")));

        return map;
    }

    private void setPT(Map<String, String> map) {
        map.put("hello", "Olá, Fan!");
        map.put("matches_day", "Partidas do Dia");
        map.put("stadiums", "Estádios");
        map.put("groups", "Grupos");
        map.put("knockout", "Mata-mata");
        map.put("teams", "Seleções");
        map.put("stats", "Estatísticas");
        map.put("favorites", "Favoritos");
        map.put("settings", "Ajustes");
        map.put("nav_home", "Início");
        map.put("nav_matches", "Jogos");
        map.put("nav_news", "Notícias");
        map.put("nav_profile", "Perfil");
        map.put("phase_groups", "Fase de Grupos");
        map.put("phase_knockout", "Mata-mata");
        map.put("phase_final", "Final");
        map.put("group_title", "Grupo");
        map.put("standings_title", "CLASSIFICAÇÃO DO GRUPO %s");
        map.put("col_team", "Time");
        map.put("next_button", "Próximo:");
        map.put("col_p", "J");
        map.put("col_w", "V");
        map.put("col_d", "E");
        map.put("col_l", "D");
        map.put("col_gd", "SG");
        map.put("col_pts", "Pts");
    }

    private void setEN(Map<String, String> map) {
        map.put("hello", "Hello, Fan!");
        map.put("matches_day", "Matches of the Day");
        map.put("stadiums", "Stadiums");
        map.put("groups", "Groups");
        map.put("knockout", "Knockout Stage");
        map.put("teams", "Teams");
        map.put("stats", "Statistics");
        map.put("favorites", "Favorites");
        map.put("settings", "Settings");
        map.put("nav_home", "Home");
        map.put("nav_matches", "Matches");
        map.put("nav_news", "News");
        map.put("nav_profile", "Profile");
        map.put("phase_groups", "Group Stage");
        map.put("phase_knockout", "Knockout Stage");
        map.put("phase_final", "Final");
        map.put("group_title", "Group");
        map.put("standings_title", "GROUP %s STANDINGS");
        map.put("col_team", "Team");
        map.put("next_button", "Next:");
        map.put("col_p", "P");
        map.put("col_w", "W");
        map.put("col_d", "D");
        map.put("col_l", "L");
        map.put("col_gd", "GD");
        map.put("col_pts", "Pts");
    }

    private void setES(Map<String, String> map) {
        map.put("hello", "¡Hola, Fan!");
        map.put("matches_day", "Partidos del Día");
        map.put("stadiums", "Estadios");
        map.put("groups", "Grupos");
        map.put("knockout", "Fase Final");
        map.put("teams", "Equipos");
        map.put("stats", "Estadísticas");
        map.put("favorites", "Favoritos");
        map.put("settings", "Ajustes");
        map.put("nav_home", "Inicio");
        map.put("nav_matches", "Partidos");
        map.put("nav_news", "Noticias");
        map.put("nav_profile", "Perfil");
        map.put("phase_groups", "Fase de Grupos");
        map.put("phase_knockout", "Fase Final");
        map.put("phase_final", "Final");
        map.put("group_title", "Grupo");
        map.put("standings_title", "POSICIONES DEL GRUPO %s");
        map.put("col_team", "Equipo");
        map.put("next_button", "Siguiente:");
        map.put("col_p", "J");
        map.put("col_w", "G");
        map.put("col_d", "E");
        map.put("col_l", "P");
        map.put("col_gd", "DG");
        map.put("col_pts", "Pts");
    }

    private void setAR(Map<String, String> map) {
        map.put("hello", "مرحباً يا مشجع!");
        map.put("matches_day", "مباريات اليوم");
        map.put("stadiums", "الملاعب");
        map.put("groups", "المجموعات");
        map.put("knockout", "مرحلة خروج المغلوب");
        map.put("teams", "الفرق");
        map.put("stats", "الإحصائيات");
        map.put("favorites", "المفضلة");
        map.put("settings", "الإعدادات");
        map.put("nav_home", "الرئيسية");
        map.put("nav_matches", "المباريات");
        map.put("nav_news", "الأخبار");
        map.put("nav_profile", "الملf الشخصي");
        map.put("phase_groups", "دور المجموعات");
        map.put("phase_knockout", "الأدوار الإقصائية");
        map.put("phase_final", "النهائي");
        map.put("group_title", "المجموعة");
        map.put("standings_title", "ترتيب المجموعة %s");
        map.put("col_team", "الفريق");
        map.put("next_button", "التالي:");
        map.put("col_p", "ل");
        map.put("col_w", "ف");
        map.put("col_d", "ت");
        map.put("col_l", "خ");
        map.put("col_gd", "ف.أ");
        map.put("col_pts", "نقاط");
    }

    private void setNL(Map<String, String> map) {
        map.put("hello", "Hallo, Fan!");
        map.put("matches_day", "Wedstrijden van de dag");
        map.put("stadiums", "Stadions");
        map.put("groups", "Groepen");
        map.put("knockout", "Knock-out fase");
        map.put("teams", "Teams");
        map.put("stats", "Statistieken");
        map.put("favorites", "Favorieten");
        map.put("settings", "Instellingen");
        map.put("nav_home", "Home");
        map.put("nav_matches", "Matchen");
        map.put("nav_news", "Nieuws");
        map.put("nav_profile", "Profiel");
        map.put("phase_groups", "Groepsfase");
        map.put("phase_knockout", "Knock-out fase");
        map.put("phase_final", "Finale");
        map.put("group_title", "Groep");
        map.put("standings_title", "GROEP %s STAND");
        map.put("col_team", "Team");
        map.put("next_button", "Volgende:");
        map.put("col_p", "G");
        map.put("col_w", "W");
        map.put("col_d", "G");
        map.put("col_l", "V");
        map.put("col_gd", "DS");
        map.put("col_pts", "Pnt");
    }

    private void setJP(Map<String, String> map) {
        map.put("hello", "こんにちは、ファン！");
        map.put("matches_day", "今日の試合");
        map.put("stadiums", "スタジアム");
        map.put("groups", "グループ");
        map.put("knockout", "決勝トーナメント");
        map.put("teams", "チーム");
        map.put("stats", "統計");
        map.put("favorites", "お気に入り");
        map.put("settings", "設定");
        map.put("nav_home", "ホーム");
        map.put("nav_matches", "試合");
        map.put("nav_news", "ニュース");
        map.put("nav_profile", "プロフィール");
        map.put("phase_groups", "グループステージ");
        map.put("phase_knockout", "決勝トーナメント");
        map.put("phase_final", "決勝");
        map.put("group_title", "グループ");
        map.put("standings_title", "グループ %s の順位");
        map.put("col_team", "チーム");
        map.put("next_button", "次へ:");
        map.put("col_p", "試");
        map.put("col_w", "勝");
        map.put("col_d", "分");
        map.put("col_l", "負");
        map.put("col_gd", "得失");
        map.put("col_pts", "点");
    }

    private void setFR(Map<String, String> map) {
        map.put("hello", "Bonjour, Fan!");
        map.put("matches_day", "Matchs du jour");
        map.put("stadiums", "Stades");
        map.put("groups", "Groupes");
        map.put("knockout", "Phase finale");
        map.put("teams", "Équipes");
        map.put("stats", "Statistiques");
        map.put("favorites", "Favoris");
        map.put("settings", "Paramètres");
        map.put("nav_home", "Accueil");
        map.put("nav_matches", "Matchs");
        map.put("nav_news", "Actualités");
        map.put("nav_profile", "Profil");
        map.put("phase_groups", "Phase de groupes");
        map.put("phase_knockout", "Phase finale");
        map.put("phase_final", "Finale");
        map.put("group_title", "Groupe");
        map.put("standings_title", "CLASSEMENT GROUPE %s");
        map.put("col_team", "Équipe");
        map.put("next_button", "Suivant:");
        map.put("col_p", "J");
        map.put("col_w", "G");
        map.put("col_d", "N");
        map.put("col_l", "P");
        map.put("col_gd", "DB");
        map.put("col_pts", "Pts");
    }

    private void setDE(Map<String, String> map) {
        map.put("hello", "Hallo, Fan!");
        map.put("matches_day", "Spiele des Tages");
        map.put("stadiums", "Stadien");
        map.put("groups", "Gruppen");
        map.put("knockout", "K.-o.-Runde");
        map.put("teams", "Teams");
        map.put("stats", "Statistiken");
        map.put("favorites", "Favoriten");
        map.put("settings", "Einstellungen");
        map.put("nav_home", "Home");
        map.put("nav_matches", "Spiele");
        map.put("nav_news", "News");
        map.put("nav_profile", "Profil");
        map.put("phase_groups", "Gruppenphase");
        map.put("phase_knockout", "K.-o.-Runde");
        map.put("phase_final", "Finale");
        map.put("group_title", "Gruppe");
        map.put("standings_title", "GRUPPE %s TABELLE");
        map.put("col_team", "Team");
        map.put("next_button", "Weiter:");
        map.put("col_p", "S");
        map.put("col_w", "G");
        map.put("col_d", "U");
        map.put("col_l", "V");
        map.put("col_gd", "TD");
        map.put("col_pts", "Pkt");
    }
}