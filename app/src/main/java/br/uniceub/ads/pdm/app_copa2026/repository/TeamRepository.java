package br.uniceub.ads.pdm.app_copa2026.repository;

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.pojo.PlayerPojo;
import br.uniceub.ads.pdm.app_copa2026.pojo.TeamPojo;

public class TeamRepository {

    // Priorizamos o seu JSON novo com dados reais
    private static final String JSON_FILE_NAME = "worldcup2026_squads_by_confederation_2";

    public static List<TeamPojo> getAllTeams(Context context) {
        List<TeamPojo> list = new ArrayList<>();
        try {
            String json = loadJSONFromAsset(context);
            if (json == null) return list;
            
            JSONObject root = new JSONObject(json);
            JSONArray confederations = root.getJSONArray("confederations");

            for (int i = 0; i < confederations.length(); i++) {
                JSONObject confObj = confederations.getJSONObject(i);
                String federationName = confObj.getString("name");
                JSONArray teams = confObj.getJSONArray("teams");
                
                for (int j = 0; j < teams.length(); j++) {
                    list.add(parseTeam(teams.getJSONObject(j), federationName));
                }
            }
        } catch (Exception e) {
            Log.e("TeamRepository", "Erro ao carregar times", e);
        }
        return list;
    }

    public static TeamPojo getTeamByName(Context context, String name) {
        try {
            String json = loadJSONFromAsset(context);
            if (json == null) return null;

            JSONObject root = new JSONObject(json);
            JSONArray confederations = root.getJSONArray("confederations");

            for (int i = 0; i < confederations.length(); i++) {
                String federationName = confederations.getJSONObject(i).getString("name");
                JSONArray teams = confederations.getJSONObject(i).getJSONArray("teams");
                for (int j = 0; j < teams.length(); j++) {
                    JSONObject obj = teams.getJSONObject(j);
                    if (obj.getString("country").equalsIgnoreCase(name)) {
                        return parseTeam(obj, federationName);
                    }
                }
            }
        } catch (Exception e) {
            Log.e("TeamRepository", "Erro ao buscar time: " + name, e);
        }
        return null;
    }

    private static TeamPojo parseTeam(JSONObject obj, String federation) throws Exception {
        String country = obj.getString("country");
        String coach = obj.getString("coach");
        String captain = obj.getString("captain");
        
        // Lendo Ranking e Melhores Resultados DIRETAMENTE do seu JSON
        String rank = obj.has("fifaRanking") ? String.valueOf(obj.get("fifaRanking")) : "45";
        String bestResult = obj.optString("bestResult", "Quarter-finals (Best)");
        
        JSONArray squadArray = obj.optJSONArray("squad");
        List<PlayerPojo> squadList = new ArrayList<>();
        if (squadArray != null) {
            for (int j = 0; j < squadArray.length(); j++) {
                JSONObject pObj = squadArray.getJSONObject(j);
                squadList.add(new PlayerPojo(
                    j + 1,
                    pObj.optString("name", "Unknown"),
                    pObj.optString("club", "Club"),
                    pObj.optString("position", "N/A").trim().toUpperCase(),
                    "ic_profile_top"
                ));
            }
        }

        return new TeamPojo(
            country, getNickname(country), federation,
            getFlagResourceName(country),
            coach, "ic_profile_top",
            captain, "ic_profile_top",
            rank, bestResult, getAppearances(country),
            squadList
        );
    }

    private static String getFlagResourceName(String country) {
        switch (country) {
            case "Algeria": return "ic_argelia";
            case "Argentina": return "ic_argentina";
            case "Australia": return "ic_australia";
            case "Austria": return "ic_austria";
            case "Belgium": return "ic_belgica";
            case "Brazil": return "ic_brasil";
            case "Canada": return "ic_canada";
            case "Cape Verde": return "ic_cabo_verde";
            case "Colombia": return "ic_colombia";
            case "Croatia": return "ic_croacia";
            case "Czech Republic": return "ic_republica_tcheca";
            case "DR Congo": return "ic_rd_congo";
            case "Ecuador": return "ic_equador";
            case "Egypt": return "ic_egito";
            case "England": return "ic_inglaterra";
            case "France": return "ic_franca";
            case "Germany": return "ic_alemanha";
            case "Ghana": return "ic_gana";
            case "Haiti": return "ic_haiti";
            case "Iran": return "ic_ira";
            case "Iraq": return "ic_iraque";
            case "Ivory Coast": return "ic_costa_do_marfim";
            case "Japan": return "ic_japao";
            case "Jordan": return "ic_jordania";
            case "Mexico": return "ic_mexico";
            case "Morocco": return "ic_marrocos";
            case "Netherlands": return "ic_holanda";
            case "New Zealand": return "ic_nova_zelandia";
            case "Norway": return "ic_noruega";
            case "Panama": return "ic_panama";
            case "Paraguay": return "ic_paraguai";
            case "Portugal": return "ic_portugal";
            case "Qatar": return "ic_catar";
            case "Saudi Arabia": return "ic_arabia_saudita";
            case "Scotland": return "ic_escocia";
            case "Senegal": return "ic_senegal";
            case "South Africa": return "ic_africa_do_sul";
            case "South Korea": return "ic_coreia_do_sul";
            case "Spain": return "ic_espanha";
            case "Sweden": return "ic_suecia";
            case "Switzerland": return "ic_suica";
            case "Tunisia": return "ic_tunisia";
            case "Turkey": return "ic_turquia";
            case "United States": return "ic_estados_unidos";
            case "Uruguay": return "ic_uruguai";
            case "Uzbekistan": return "ic_uzbequistao";
            case "Curaçao": return "ic_curacau";
            case "Bosnia and Herzegovina": return "ic_bosnia";
            default: return "ic_logo_2";
        }
    }

    private static String getNickname(String country) {
        switch (country) {
            case "Brazil": return "Seleção Canarinho";
            case "Argentina": return "La Albiceleste";
            case "France": return "Les Bleus";
            case "England": return "The Three Lions";
            case "Spain": return "La Roja";
            default: return "National Team";
        }
    }

    private static int getAppearances(String country) {
        if (country.equals("Brazil")) return 22;
        if (country.equals("Germany")) return 20;
        if (country.equals("Argentina")) return 18;
        return 10;
    }

    private static String loadJSONFromAsset(Context context) {
        try {
            int resId = context.getResources().getIdentifier(JSON_FILE_NAME, "raw", context.getPackageName());
            if (resId == 0) {
                resId = context.getResources().getIdentifier("worldcup2026_squads_by_confederation", "raw", context.getPackageName());
            }
            if (resId == 0) return null;
            
            InputStream is = context.getResources().openRawResource(resId);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            return new String(buffer, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            return null;
        }
    }
}
