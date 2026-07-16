package br.uniceub.ads.pdm.app_copa2026;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.database.ConexaoSqlite;
import br.uniceub.ads.pdm.app_copa2026.model.PartidaModel;
import br.uniceub.ads.pdm.app_copa2026.network.ApiSportsService;
import br.uniceub.ads.pdm.app_copa2026.network.models.FixtureResponse;
import br.uniceub.ads.pdm.app_copa2026.pojo.Match;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MatchRepository {
    private ApiSportsService service;
    private PartidaModel partidaModel;
    private ConexaoSqlite conexao;

    public MatchRepository(Context context) {
        Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("https://v3.football.api-sports.io/")
            .addConverterFactory(GsonConverterFactory.create())
            .build();
        this.service = retrofit.create(ApiSportsService.class);
        this.partidaModel = new PartidaModel(context);
        this.conexao = new ConexaoSqlite(context);
    }

    public void fetchAndSyncMatches(OnSyncCompleteListener callback) {
        service.getMatches(1, 2026).enqueue(new Callback<FixtureResponse>() {
            @Override
            public void onResponse(Call<FixtureResponse> call, Response<FixtureResponse> res) {
                // TRAVA DE SEGURANÇA: Só atualiza se a API trouxer dados reais
                if (res.isSuccessful() && res.body() != null && res.body().response != null && !res.body().response.isEmpty()) {
                    updateDatabase(res.body().response);
                    callback.onSuccess(partidaModel.listarMatchesParaChaveamento());
                } else {
                    // Se a API falhar ou vier vazia, avisa o erro mas permite carregar o banco local
                    callback.onError("API Empty or Error: " + res.code());
                }
            }
            @Override public void onFailure(Call<FixtureResponse> call, Throwable t) { callback.onError(t.getMessage()); }
        });
    }

    public void syncLiveMatches(String date, OnSyncCompleteListener callback) {
        service.getMatchesByDate(1, 2026, date).enqueue(new Callback<FixtureResponse>() {
            @Override
            public void onResponse(Call<FixtureResponse> call, Response<FixtureResponse> res) {
                if (res.isSuccessful() && res.body() != null && res.body().response != null && !res.body().response.isEmpty()) {
                    updateDatabase(res.body().response);
                    callback.onSuccess(null);
                } else {
                    callback.onError("API Empty or Error");
                }
            }
            @Override public void onFailure(Call<FixtureResponse> call, Throwable t) { callback.onError(t.getMessage()); }
        });
    }

    private void updateDatabase(List<FixtureResponse.ResponseItem> apiMatches) {
        SQLiteDatabase db = conexao.getWritableDatabase();
        for (FixtureResponse.ResponseItem item : apiMatches) {
            ContentValues values = new ContentValues();
            values.put("gols_selecao1", item.goals.home != null ? item.goals.home : 0);
            values.put("gols_selecao2", item.goals.away != null ? item.goals.away : 0);
            values.put("status", item.fixture.status.shortStatus);

            if (item.score != null && item.score.penalty != null) {
                values.put("penaltis_selecao1", item.score.penalty.home != null ? item.score.penalty.home : 0);
                values.put("penaltis_selecao2", item.score.penalty.away != null ? item.score.penalty.away : 0);
            }

            updateKnockoutTeams(db, item);
            db.update("Partidas", values, "id = ?", new String[]{String.valueOf(item.fixture.id)});
        }
        db.close();
    }

    private void updateKnockoutTeams(SQLiteDatabase db, FixtureResponse.ResponseItem apiMatch) {
        int idHome = getTeamIdByName(db, apiMatch.teams.home.name);
        int idAway = getTeamIdByName(db, apiMatch.teams.away.name);
        
        ContentValues v = new ContentValues();
        if (idHome != -1) v.put("id_selecao1", idHome);
        if (idAway != -1) v.put("id_selecao2", idAway);
        
        if (v.size() > 0) {
            db.update("Partidas", v, "id = ?", new String[]{String.valueOf(apiMatch.fixture.id)});
        }
    }

    private int getTeamIdByName(SQLiteDatabase db, String name) {
        Cursor c = db.rawQuery("SELECT id FROM Selecoes WHERE nome = ? OR sigla = ?", new String[]{name, name});
        int id = -1;
        if (c.moveToFirst()) id = c.getInt(0);
        c.close();
        return id;
    }

    public interface OnSyncCompleteListener {
        void onSuccess(List<Match> matches);
        void onError(String error);
    }
}
