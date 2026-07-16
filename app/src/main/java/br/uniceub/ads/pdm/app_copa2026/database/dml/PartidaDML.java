package br.uniceub.ads.pdm.app_copa2026.database.dml;

import android.database.sqlite.SQLiteDatabase;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoSelecao;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoEstadios;

public class PartidaDML {

    public static void insert(SQLiteDatabase db) {
        // GRUPO A
        inserir(db, 1, CodigoSelecao.MEXICO, CodigoSelecao.AFRICA_DO_SUL, 2, 0, "2026-06-11 16:00", CodigoEstadios.CIDADE_MEXICO, "FT");
        inserir(db, 1, CodigoSelecao.COREIA_DO_SUL, CodigoSelecao.REPUBLICA_TCHECA, 2, 1, "2026-06-11 23:00", CodigoEstadios.GUADALAJARA, "FT");
        inserir(db, 1, CodigoSelecao.REPUBLICA_TCHECA, CodigoSelecao.AFRICA_DO_SUL, 1, 1, "2026-06-18 13:00", CodigoEstadios.ATLANTA, "FT");
        inserir(db, 1, CodigoSelecao.MEXICO, CodigoSelecao.COREIA_DO_SUL, 1, 0, "2026-06-18 22:00", CodigoEstadios.GUADALAJARA, "FT");
        inserir(db, 1, CodigoSelecao.AFRICA_DO_SUL, CodigoSelecao.COREIA_DO_SUL, 1, 0, "2026-06-24 22:00", CodigoEstadios.MONTERREY, "FT");
        inserir(db, 1, CodigoSelecao.REPUBLICA_TCHECA, CodigoSelecao.MEXICO, 0, 3, "2026-06-24 22:00", CodigoEstadios.CIDADE_MEXICO, "FT");

        // ... Outros grupos mantidos ...

        // MATA-MATA - RODADA DE 32 (Oitavas 1-16)
        inserirMataMata(db, 201, 301, 0, CodigoSelecao.AFRICA_DO_SUL, CodigoSelecao.CANADA, 0, 1, 0, 0, "FT", "2026-06-28 16:00", CodigoEstadios.LOS_ANGELES);
        inserirMataMata(db, 202, 303, 0, CodigoSelecao.BRASIL, CodigoSelecao.JAPAO, 2, 1, 0, 0, "FT", "2026-06-29 14:00", CodigoEstadios.HOUSTON);
        inserirMataMata(db, 203, 302, 0, CodigoSelecao.ALEMANHA, CodigoSelecao.PARAGUAI, 1, 1, 3, 4, "FT", "2026-06-29 17:30", CodigoEstadios.BOSTON);
        inserirMataMata(db, 204, 301, 1, CodigoSelecao.HOLANDA, CodigoSelecao.MARROCOS, 1, 1, 2, 3, "FT", "2026-06-29 22:00", CodigoEstadios.MONTERREY);
        inserirMataMata(db, 205, 303, 1, CodigoSelecao.COSTA_DO_MARFIM, CodigoSelecao.NORUEGA, 1, 2, 0, 0, "FT", "2026-06-30 14:00", CodigoEstadios.DALLAS);
        inserirMataMata(db, 206, 302, 1, CodigoSelecao.FRANCA, CodigoSelecao.SUECIA, 3, 0, 0, 0, "FT", "2026-06-30 18:00", CodigoEstadios.NOVA_YORK);
        inserirMataMata(db, 207, 304, 0, CodigoSelecao.MEXICO, CodigoSelecao.EQUADOR, 2, 0, 0, 0, "FT", "2026-06-30 22:00", CodigoEstadios.CIDADE_MEXICO);
        inserirMataMata(db, 208, 304, 1, CodigoSelecao.INGLATERRA, CodigoSelecao.RD_CONGO, 2, 1, 0, 0, "FT", "2026-07-01 13:00", CodigoEstadios.ATLANTA);
        inserirMataMata(db, 209, 306, 1, CodigoSelecao.BELGICA, CodigoSelecao.SENEGAL, 3, 2, 0, 0, "FT", "2026-07-01 17:00", CodigoEstadios.SEATTLE);
        inserirMataMata(db, 210, 306, 0, CodigoSelecao.ESTADOS_UNIDOS, CodigoSelecao.BOSNIA, 2, 0, 0, 0, "FT", "2026-07-01 21:00", CodigoEstadios.SAN_FRANCISCO);
        
        inserirMataMata(db, 211, 305, 1, CodigoSelecao.ESPANHA, CodigoSelecao.AUSTRIA, 0, 0, 0, 0, "NS", "2026-07-02 16:00", CodigoEstadios.LOS_ANGELES);
        inserirMataMata(db, 212, 305, 0, CodigoSelecao.PORTUGAL, CodigoSelecao.CROACIA, 0, 0, 0, 0, "NS", "2026-07-02 20:00", CodigoEstadios.TORONTO);
        inserirMataMata(db, 213, 308, 0, CodigoSelecao.SUICA, CodigoSelecao.ARGELIA, 0, 0, 0, 0, "NS", "2026-07-03 00:00", CodigoEstadios.VANCOUVER);
        inserirMataMata(db, 214, 307, 1, CodigoSelecao.AUSTRALIA, CodigoSelecao.EGITO, 0, 0, 0, 0, "NS", "2026-07-03 15:00", CodigoEstadios.DALLAS);
        inserirMataMata(db, 215, 307, 0, CodigoSelecao.ARGENTINA, CodigoSelecao.CABO_VERDE, 0, 0, 0, 0, "NS", "2026-07-03 19:00", CodigoEstadios.MIAMI);
        inserirMataMata(db, 216, 308, 1, CodigoSelecao.COLOMBIA, CodigoSelecao.GANA, 0, 0, 0, 0, "NS", "2026-07-03 22:30", CodigoEstadios.KANSAS);

        // OITAVAS DE FINAL (Baseado nos prints - 04/07 a 07/07)
        // oitavas 2
        inserirMataMata(db, 301, 401, 0, CodigoSelecao.CANADA, CodigoSelecao.MARROCOS, 0, 0, 0, 0, "NS", "2026-07-04 14:00", CodigoEstadios.HOUSTON);
        // oitavas 1
        inserirMataMata(db, 302, 401, 1, CodigoSelecao.PARAGUAI, CodigoSelecao.FRANCA, 0, 0, 0, 0, "NS", "2026-07-04 18:00", CodigoEstadios.FILADELFIA);
        
        // oitavas 5
        inserirMataMata(db, 303, 402, 0, CodigoSelecao.BRASIL, CodigoSelecao.NORUEGA, 0, 0, 0, 0, "NS", "2026-07-05 17:00", CodigoEstadios.NOVA_YORK);
        // oitavas 6
        inserirMataMata(db, 304, 402, 1, CodigoSelecao.MEXICO, CodigoSelecao.INGLATERRA, 0, 0, 0, 0, "NS", "2026-07-05 21:00", CodigoEstadios.CIDADE_MEXICO);

        // oitavas 3
        inserirMataMata(db, 305, 403, 0, null, null, 0, 0, 0, 0, "TBD", "2026-07-06 16:00", CodigoEstadios.DALLAS);
        // oitavas 4
        inserirMataMata(db, 306, 403, 1, CodigoSelecao.ESTADOS_UNIDOS, CodigoSelecao.BELGICA, 0, 0, 0, 0, "NS", "2026-07-06 21:00", CodigoEstadios.SEATTLE);

        // oitavas 7
        inserirMataMata(db, 307, 404, 0, null, null, 0, 0, 0, 0, "TBD", "2026-07-07 13:00", CodigoEstadios.ATLANTA);
        // oitavas 8
        inserirMataMata(db, 308, 404, 1, null, null, 0, 0, 0, 0, "TBD", "2026-07-07 17:00", CodigoEstadios.VANCOUVER);
    }

    private static void inserir(SQLiteDatabase db, int idGrupo, CodigoSelecao s1, CodigoSelecao s2, int g1, int g2, String data, CodigoEstadios estadio, String status) {
        String subQueryS1 = "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s1.getValor() + ")";
        String subQueryS2 = "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s2.getValor() + ")";
        db.execSQL("INSERT INTO Partidas (id_grupo, id_selecao1, id_selecao2, gols_selecao1, gols_selecao2, data_hora, id_estadio, status) " +
                "VALUES (" + idGrupo + ", " + subQueryS1 + ", " + subQueryS2 + ", " + g1 + ", " + g2 + ", '" + data + "', " +
                "(SELECT id FROM Estadios WHERE codigo_estadio_enum = " + estadio.getValor() + "), '" + status + "');");
    }

    private static void inserirMataMata(SQLiteDatabase db, int id, int nextId, int slot, CodigoSelecao s1, CodigoSelecao s2, int g1, int g2, int p1, int p2, String status, String data, CodigoEstadios estadio) {
        String valS1 = (s1 != null) ? "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s1.getValor() + ")" : "NULL";
        String valS2 = (s2 != null) ? "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s2.getValor() + ")" : "NULL";
        String valEstadio = (estadio != null) ? "(SELECT id FROM Estadios WHERE codigo_estadio_enum = " + estadio.getValor() + ")" : "NULL";

        db.execSQL("INSERT INTO Partidas (id, id_proxima_partida, slot_proxima_partida, id_selecao1, id_selecao2, gols_selecao1, gols_selecao2, penaltis_selecao1, penaltis_selecao2, status, data_hora, id_estadio) " +
                "VALUES (" + id + ", " + nextId + ", " + slot + ", " + valS1 + ", " + valS2 + ", " + g1 + ", " + g2 + ", " + p1 + ", " + p2 + ", '" + status + "', '" + data + "', " + valEstadio + ");");
    }
}
