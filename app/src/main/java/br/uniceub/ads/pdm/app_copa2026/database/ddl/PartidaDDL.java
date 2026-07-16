package br.uniceub.ads.pdm.app_copa2026.database.ddl;

import android.database.sqlite.SQLiteDatabase;

public class PartidaDDL {
    public static void create(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Partidas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_grupo INTEGER, " +
                "id_selecao1 INTEGER, " +
                "id_selecao2 INTEGER, " +
                "id_estadio INTEGER, " +
                "gols_selecao1 INTEGER DEFAULT 0, " +
                "gols_selecao2 INTEGER DEFAULT 0, " +
                "penaltis_selecao1 INTEGER DEFAULT 0, " +
                "penaltis_selecao2 INTEGER DEFAULT 0, " +
                "data_hora TEXT, " +
                "status TEXT, " + // Alterado para TEXT para suportar FT, LIVE, etc.
                "id_proxima_partida INTEGER DEFAULT -1, " +
                "slot_proxima_partida INTEGER DEFAULT 0, " +
                "FOREIGN KEY(id_grupo) REFERENCES Grupos(id), " +
                "FOREIGN KEY(id_selecao1) REFERENCES Selecoes(id), " +
                "FOREIGN KEY(id_selecao2) REFERENCES Selecoes(id), " +
                "FOREIGN KEY(id_estadio) REFERENCES Estadios(id));");
    }
}