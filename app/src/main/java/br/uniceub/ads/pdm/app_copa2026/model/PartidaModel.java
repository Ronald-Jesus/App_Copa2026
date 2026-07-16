package br.uniceub.ads.pdm.app_copa2026.model;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import br.uniceub.ads.pdm.app_copa2026.database.ConexaoSqlite;
import br.uniceub.ads.pdm.app_copa2026.pojo.Match;
import br.uniceub.ads.pdm.app_copa2026.pojo.MatchDayItem;
import br.uniceub.ads.pdm.app_copa2026.pojo.PartidaPojo;

public class PartidaModel {
    private SQLiteDatabase db;
    private ConexaoSqlite conexao;

    public PartidaModel(Context context) {
        this.conexao = new ConexaoSqlite(context);
    }

    public List<MatchDayItem> getPartidasPorData(String data) {
        List<MatchDayItem> lista = new ArrayList<>();
        db = conexao.getReadableDatabase();

        String sql = "SELECT p.id, s1.sigla as sigla1, s1.escudo as escudo1, " +
                     "s2.sigla as sigla2, s2.escudo as escudo2, " +
                     "p.gols_selecao1, p.gols_selecao2, p.data_hora, e.nome as estadio, p.status, " +
                     "p.penaltis_selecao1, p.penaltis_selecao2 " +
                     "FROM Partidas p " +
                     "LEFT JOIN Selecoes s1 ON p.id_selecao1 = s1.id " +
                     "LEFT JOIN Selecoes s2 ON p.id_selecao2 = s2.id " +
                     "LEFT JOIN Estadios e ON p.id_estadio = e.id " +
                     "WHERE p.data_hora LIKE ? || '%' " +
                     "ORDER BY p.data_hora ASC";

        Cursor cursor = db.rawQuery(sql, new String[]{data});
        processCursorToMatchDayItems(cursor, lista);
        cursor.close();
        db.close();
        return lista;
    }

    public List<MatchDayItem> getProximasPartidasPorSelecoes(Set<String> siglasFavoritas) {
        List<MatchDayItem> lista = new ArrayList<>();
        if (siglasFavoritas == null || siglasFavoritas.isEmpty()) return lista;

        db = conexao.getReadableDatabase();
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < siglasFavoritas.size(); i++) {
            sb.append("?");
            if (i < siglasFavoritas.size() - 1) sb.append(",");
        }

        String sql = "SELECT p.id, s1.sigla as sigla1, s1.escudo as escudo1, " +
                     "s2.sigla as sigla2, s2.escudo as escudo2, " +
                     "p.gols_selecao1, p.gols_selecao2, p.data_hora, e.nome as estadio, p.status, " +
                     "p.penaltis_selecao1, p.penaltis_selecao2 " +
                     "FROM Partidas p " +
                     "LEFT JOIN Selecoes s1 ON p.id_selecao1 = s1.id " +
                     "LEFT JOIN Selecoes s2 ON p.id_selecao2 = s2.id " +
                     "LEFT JOIN Estadios e ON p.id_estadio = e.id " +
                     "WHERE (s1.sigla IN (" + sb + ") OR s2.sigla IN (" + sb + ")) " +
                     "AND (p.status = 'NS' OR p.status = 'TBD' OR p.status = 'LIVE' OR p.status = '1H' OR p.status = '2H' OR p.status = 'HT') " +
                     "ORDER BY p.data_hora ASC";

        String[] selectionArgs = new String[siglasFavoritas.size() * 2];
        int idx = 0;
        for (String sigla : siglasFavoritas) selectionArgs[idx++] = sigla;
        for (String sigla : siglasFavoritas) selectionArgs[idx++] = sigla;

        Cursor cursor = db.rawQuery(sql, selectionArgs);
        processCursorToMatchDayItems(cursor, lista);
        cursor.close();
        db.close();
        return lista;
    }

    private void processCursorToMatchDayItems(Cursor cursor, List<MatchDayItem> lista) {
        while (cursor.moveToNext()) {
            String dataHoraFull = cursor.getString(cursor.getColumnIndexOrThrow("data_hora"));
            String apenasHora = "TBD";
            if (dataHoraFull != null && dataHoraFull.contains(" ")) {
                apenasHora = dataHoraFull.substring(dataHoraFull.indexOf(" ") + 1);
            }

            lista.add(new MatchDayItem(
                cursor.getInt(0),
                cursor.getString(1) != null ? cursor.getString(1) : "TBD", 
                cursor.getString(2),
                cursor.getString(3) != null ? cursor.getString(3) : "TBD", 
                cursor.getString(4),
                cursor.getInt(5), cursor.getInt(6),
                apenasHora, 
                cursor.getString(8) != null ? cursor.getString(8) : "Stadium TBD",
                cursor.getString(9),
                cursor.getInt(cursor.getColumnIndexOrThrow("penaltis_selecao1")),
                cursor.getInt(cursor.getColumnIndexOrThrow("penaltis_selecao2")),
                false 
            ));
        }
    }

    public List<Match> listarMatchesParaChaveamento() {
        List<Match> lista = new ArrayList<>();
        db = conexao.getReadableDatabase();
        String sql = "SELECT p.*, s1.sigla as sigla1, s1.escudo as escudo1, s2.sigla as sigla2, s2.escudo as escudo2 " +
                "FROM Partidas p " +
                "LEFT JOIN Selecoes s1 ON p.id_selecao1 = s1.id " +
                "LEFT JOIN Selecoes s2 ON p.id_selecao2 = s2.id " +
                "WHERE p.id_proxima_partida IS NOT NULL OR p.id >= 201";

        Cursor cursor = db.rawQuery(sql, null);
        while (cursor.moveToNext()) {
            Match m = new Match(
                cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getInt(cursor.getColumnIndexOrThrow("id_proxima_partida")),
                cursor.getInt(cursor.getColumnIndexOrThrow("slot_proxima_partida")),
                cursor.getString(cursor.getColumnIndexOrThrow("sigla1")),
                cursor.getString(cursor.getColumnIndexOrThrow("escudo1")),
                cursor.getString(cursor.getColumnIndexOrThrow("sigla2")),
                cursor.getString(cursor.getColumnIndexOrThrow("escudo2")),
                cursor.getString(cursor.getColumnIndexOrThrow("status")),
                cursor.getInt(cursor.getColumnIndexOrThrow("gols_selecao1")),
                cursor.getInt(cursor.getColumnIndexOrThrow("gols_selecao2")),
                cursor.getInt(cursor.getColumnIndexOrThrow("penaltis_selecao1")),
                cursor.getInt(cursor.getColumnIndexOrThrow("penaltis_selecao2"))
            );
            lista.add(m);
        }
        cursor.close();
        db.close();
        return lista;
    }

    public List<PartidaPojo> listarPartidasPorGrupo(int idGrupo) {
        List<PartidaPojo> lista = new ArrayList<>();
        db = conexao.getReadableDatabase();
        String sql = "SELECT p.*, s1.nome as nome1, s1.escudo as escudo1, s2.nome as nome2, s2.escudo as escudo2 " +
                "FROM Partidas p " +
                "LEFT JOIN Selecoes s1 ON p.id_selecao1 = s1.id " +
                "LEFT JOIN Selecoes s2 ON p.id_selecao2 = s2.id " +
                "WHERE p.id_grupo = " + idGrupo + " " +
                "ORDER BY p.data_hora ASC";

        Cursor cursor = db.rawQuery(sql, null);
        while (cursor.moveToNext()) {
            PartidaPojo pojo = new PartidaPojo();
            pojo.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            pojo.setIdGrupo(cursor.getInt(cursor.getColumnIndexOrThrow("id_grupo")));
            pojo.setNomeSelecao1(cursor.getString(cursor.getColumnIndexOrThrow("nome1")));
            pojo.setEscudoSelecao1(cursor.getString(cursor.getColumnIndexOrThrow("escudo1")));
            pojo.setNomeSelecao2(cursor.getString(cursor.getColumnIndexOrThrow("nome2")));
            pojo.setEscudoSelecao2(cursor.getString(cursor.getColumnIndexOrThrow("escudo2")));
            pojo.setGolsSelecao1(cursor.getInt(cursor.getColumnIndexOrThrow("gols_selecao1")));
            pojo.setGolsSelecao2(cursor.getInt(cursor.getColumnIndexOrThrow("gols_selecao2")));
            pojo.setDataHora(cursor.getString(cursor.getColumnIndexOrThrow("data_hora")));
            lista.add(pojo);
        }
        cursor.close();
        db.close();
        return lista;
    }
}