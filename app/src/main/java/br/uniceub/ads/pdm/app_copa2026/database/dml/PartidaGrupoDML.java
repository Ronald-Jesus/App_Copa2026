package br.uniceub.ads.pdm.app_copa2026.database.dml;

import android.database.sqlite.SQLiteDatabase;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoSelecao;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoEstadios;

public class PartidaGrupoDML {

    public static void insert(SQLiteDatabase db) {
        // GRUPO A
        inserir(db, 1, CodigoSelecao.MEXICO, CodigoSelecao.AFRICA_DO_SUL, 2, 0, "2026-06-11 16:00", CodigoEstadios.CIDADE_MEXICO);
        inserir(db, 1, CodigoSelecao.COREIA_DO_SUL, CodigoSelecao.REPUBLICA_TCHECA, 2, 1, "2026-06-11 23:00", CodigoEstadios.GUADALAJARA);
        inserir(db, 1, CodigoSelecao.REPUBLICA_TCHECA, CodigoSelecao.AFRICA_DO_SUL, 1, 1, "2026-06-18 13:00", CodigoEstadios.ATLANTA);
        inserir(db, 1, CodigoSelecao.MEXICO, CodigoSelecao.COREIA_DO_SUL, 1, 0, "2026-06-18 22:00", CodigoEstadios.GUADALAJARA);
        inserir(db, 1, CodigoSelecao.AFRICA_DO_SUL, CodigoSelecao.COREIA_DO_SUL, 1, 0, "2026-06-24 22:00", CodigoEstadios.MONTERREY);
        inserir(db, 1, CodigoSelecao.REPUBLICA_TCHECA, CodigoSelecao.MEXICO, 0, 3, "2026-06-24 22:00", CodigoEstadios.CIDADE_MEXICO);

        // GRUPO B
        inserir(db, 2, CodigoSelecao.CANADA, CodigoSelecao.BOSNIA, 1, 1, "2026-06-12 16:00", CodigoEstadios.TORONTO);
        inserir(db, 2, CodigoSelecao.CATAR, CodigoSelecao.SUICA, 1, 1, "2026-06-13 16:00", CodigoEstadios.SAN_FRANCISCO);
        inserir(db, 2, CodigoSelecao.SUICA, CodigoSelecao.BOSNIA, 4, 1, "2026-06-18 16:00", CodigoEstadios.LOS_ANGELES);
        inserir(db, 2, CodigoSelecao.CANADA, CodigoSelecao.CATAR, 6, 0, "2026-06-18 19:00", CodigoEstadios.VANCOUVER);
        inserir(db, 2, CodigoSelecao.SUICA, CodigoSelecao.CANADA, 2, 1, "2026-06-24 16:00", CodigoEstadios.VANCOUVER);
        inserir(db, 2, CodigoSelecao.BOSNIA, CodigoSelecao.CATAR, 3, 1, "2026-06-24 16:00", CodigoEstadios.SEATTLE);

        // GRUPO C
        inserir(db, 3, CodigoSelecao.BRASIL, CodigoSelecao.MARROCOS, 1, 1, "2026-06-13 19:00", CodigoEstadios.NOVA_YORK);
        inserir(db, 3, CodigoSelecao.HAITI, CodigoSelecao.ESCOCIA, 0, 1, "2026-06-13 22:00", CodigoEstadios.BOSTON);
        inserir(db, 3, CodigoSelecao.ESCOCIA, CodigoSelecao.MARROCOS, 0, 1, "2026-06-19 19:00", CodigoEstadios.BOSTON);
        inserir(db, 3, CodigoSelecao.BRASIL, CodigoSelecao.HAITI, 3, 0, "2026-06-19 21:30", CodigoEstadios.FILADELFIA);
        inserir(db, 3, CodigoSelecao.MARROCOS, CodigoSelecao.HAITI, 4, 2, "2026-06-24 19:00", CodigoEstadios.ATLANTA);
        inserir(db, 3, CodigoSelecao.ESCOCIA, CodigoSelecao.BRASIL, 0, 3, "2026-06-24 19:00", CodigoEstadios.MIAMI);

        // GRUPO D
        inserir(db, 4, CodigoSelecao.ESTADOS_UNIDOS, CodigoSelecao.PARAGUAI, 4, 1, "2026-06-12 22:00", CodigoEstadios.LOS_ANGELES);
        inserir(db, 4, CodigoSelecao.AUSTRALIA, CodigoSelecao.TURQUIA, 2, 0, "2026-06-14 01:00", CodigoEstadios.VANCOUVER);
        inserir(db, 4, CodigoSelecao.ESTADOS_UNIDOS, CodigoSelecao.AUSTRALIA, 2, 0, "2026-06-19 16:00", CodigoEstadios.SEATTLE);
        inserir(db, 4, CodigoSelecao.TURQUIA, CodigoSelecao.PARAGUAI, 0, 1, "2026-06-20 00:00", CodigoEstadios.SAN_FRANCISCO);
        inserir(db, 4, CodigoSelecao.TURQUIA, CodigoSelecao.ESTADOS_UNIDOS, 3, 2, "2026-06-25 23:00", CodigoEstadios.LOS_ANGELES);
        inserir(db, 4, CodigoSelecao.PARAGUAI, CodigoSelecao.AUSTRALIA, 0, 0, "2026-06-25 23:00", CodigoEstadios.SAN_FRANCISCO);

        // GRUPO E
        inserir(db, 5, CodigoSelecao.ALEMANHA, CodigoSelecao.CURACAU, 7, 1, "2026-06-14 14:00", CodigoEstadios.HOUSTON);
        inserir(db, 5, CodigoSelecao.COSTA_DO_MARFIM, CodigoSelecao.EQUADOR, 1, 0, "2026-06-14 20:00", CodigoEstadios.FILADELFIA);
        inserir(db, 5, CodigoSelecao.ALEMANHA, CodigoSelecao.COSTA_DO_MARFIM, 2, 1, "2026-06-20 17:00", CodigoEstadios.TORONTO);
        inserir(db, 5, CodigoSelecao.EQUADOR, CodigoSelecao.CURACAU, 0, 0, "2026-06-20 21:00", CodigoEstadios.KANSAS);
        inserir(db, 5, CodigoSelecao.EQUADOR, CodigoSelecao.ALEMANHA, 2, 1, "2026-06-25 17:00", CodigoEstadios.NOVA_YORK);
        inserir(db, 5, CodigoSelecao.CURACAU, CodigoSelecao.COSTA_DO_MARFIM, 0, 2, "2026-06-25 17:00", CodigoEstadios.FILADELFIA);

        // GRUPO F
        inserir(db, 6, CodigoSelecao.HOLANDA, CodigoSelecao.JAPAO, 2, 2, "2026-06-14 17:00", CodigoEstadios.DALLAS);
        inserir(db, 6, CodigoSelecao.SUECIA, CodigoSelecao.TUNISIA, 5, 1, "2026-06-14 23:00", CodigoEstadios.MONTERREY);
        inserir(db, 6, CodigoSelecao.HOLANDA, CodigoSelecao.SUECIA, 5, 1, "2026-06-20 14:00", CodigoEstadios.HOUSTON);
        inserir(db, 6, CodigoSelecao.TUNISIA, CodigoSelecao.JAPAO, 0, 4, "2026-06-21 01:00", CodigoEstadios.MONTERREY);
        inserir(db, 6, CodigoSelecao.TUNISIA, CodigoSelecao.HOLANDA, 1, 3, "2026-06-25 20:00", CodigoEstadios.KANSAS);
        inserir(db, 6, CodigoSelecao.JAPAO, CodigoSelecao.SUECIA, 1, 1, "2026-06-25 20:00", CodigoEstadios.DALLAS);

        // GRUPO G
        inserir(db, 7, CodigoSelecao.BELGICA, CodigoSelecao.EGITO, 1, 1, "2026-06-15 16:00", CodigoEstadios.SEATTLE);
        inserir(db, 7, CodigoSelecao.IRA, CodigoSelecao.NOVA_ZELANDIA, 2, 2, "2026-06-15 22:00", CodigoEstadios.LOS_ANGELES);
        inserir(db, 7, CodigoSelecao.BELGICA, CodigoSelecao.IRA, 0, 0, "2026-06-21 16:00", CodigoEstadios.LOS_ANGELES);
        inserir(db, 7, CodigoSelecao.NOVA_ZELANDIA, CodigoSelecao.EGITO, 1, 3, "2026-06-21 22:00", CodigoEstadios.VANCOUVER);
        inserir(db, 7, CodigoSelecao.EGITO, CodigoSelecao.IRA, 1, 1, "2026-06-27 00:00", CodigoEstadios.SEATTLE);
        inserir(db, 7, CodigoSelecao.NOVA_ZELANDIA, CodigoSelecao.BELGICA, 1, 5, "2026-06-27 00:00", CodigoEstadios.VANCOUVER);

        // GRUPO H
        inserir(db, 8, CodigoSelecao.ESPANHA, CodigoSelecao.CABO_VERDE, 0, 0, "2026-06-15 13:00", CodigoEstadios.ATLANTA);
        inserir(db, 8, CodigoSelecao.ARABIA_SAUDITA, CodigoSelecao.URUGUAI, 1, 1, "2026-06-15 19:00", CodigoEstadios.MIAMI);
        inserir(db, 8, CodigoSelecao.ESPANHA, CodigoSelecao.ARABIA_SAUDITA, 4, 0, "2026-06-21 13:00", CodigoEstadios.ATLANTA);
        inserir(db, 8, CodigoSelecao.URUGUAI, CodigoSelecao.CABO_VERDE, 2, 2, "2026-06-21 19:00", CodigoEstadios.MIAMI);
        inserir(db, 8, CodigoSelecao.CABO_VERDE, CodigoSelecao.ARABIA_SAUDITA, 0, 0, "2026-06-26 21:00", CodigoEstadios.HOUSTON);
        inserir(db, 8, CodigoSelecao.URUGUAI, CodigoSelecao.ESPANHA, 0, 1, "2026-06-26 21:00", CodigoEstadios.GUADALAJARA);

        // GRUPO I
        inserir(db, 9, CodigoSelecao.FRANCA, CodigoSelecao.SENEGAL, 3, 1, "2026-06-16 16:00", CodigoEstadios.NOVA_YORK);
        inserir(db, 9, CodigoSelecao.IRAQUE, CodigoSelecao.NORUEGA, 1, 4, "2026-06-16 19:00", CodigoEstadios.BOSTON);
        inserir(db, 9, CodigoSelecao.FRANCA, CodigoSelecao.IRAQUE, 3, 0, "2026-06-22 18:00", CodigoEstadios.FILADELFIA);
        inserir(db, 9, CodigoSelecao.NORUEGA, CodigoSelecao.SENEGAL, 3, 2, "2026-06-22 21:00", CodigoEstadios.NOVA_YORK);
        inserir(db, 9, CodigoSelecao.SENEGAL, CodigoSelecao.IRAQUE, 5, 0, "2026-06-26 16:00", CodigoEstadios.TORONTO);
        inserir(db, 9, CodigoSelecao.NORUEGA, CodigoSelecao.FRANCA, 1, 4, "2026-06-26 16:00", CodigoEstadios.BOSTON);

        // GRUPO J
        inserir(db, 10, CodigoSelecao.ARGENTINA, CodigoSelecao.ARGELIA, 3, 0, "2026-06-16 22:00", CodigoEstadios.KANSAS);
        inserir(db, 10, CodigoSelecao.AUSTRIA, CodigoSelecao.JORDANIA, 3, 1, "2026-06-17 01:00", CodigoEstadios.SAN_FRANCISCO);
        inserir(db, 10, CodigoSelecao.ARGENTINA, CodigoSelecao.AUSTRIA, 2, 0, "2026-06-22 14:00", CodigoEstadios.DALLAS);
        inserir(db, 10, CodigoSelecao.JORDANIA, CodigoSelecao.ARGELIA, 1, 2, "2026-06-23 00:00", CodigoEstadios.SAN_FRANCISCO);
        inserir(db, 10, CodigoSelecao.JORDANIA, CodigoSelecao.ARGENTINA, 1, 3, "2026-06-27 23:00", CodigoEstadios.DALLAS);
        inserir(db, 10, CodigoSelecao.ARGELIA, CodigoSelecao.AUSTRIA, 3, 3, "2026-06-27 23:00", CodigoEstadios.KANSAS);

        // GRUPO K
        inserir(db, 11, CodigoSelecao.PORTUGAL, CodigoSelecao.RD_CONGO, 1, 1, "2026-06-17 14:00", CodigoEstadios.HOUSTON);
        inserir(db, 11, CodigoSelecao.UZBEQUISTAO, CodigoSelecao.COLOMBIA, 1, 3, "2026-06-17 23:00", CodigoEstadios.CIDADE_MEXICO);
        inserir(db, 11, CodigoSelecao.PORTUGAL, CodigoSelecao.UZBEQUISTAO, 5, 0, "2026-06-23 14:00", CodigoEstadios.HOUSTON);
        inserir(db, 11, CodigoSelecao.COLOMBIA, CodigoSelecao.RD_CONGO, 1, 0, "2026-06-23 23:00", CodigoEstadios.GUADALAJARA);
        inserir(db, 11, CodigoSelecao.RD_CONGO, CodigoSelecao.UZBEQUISTAO, 3, 1, "2026-06-27 20:30", CodigoEstadios.ATLANTA);
        inserir(db, 11, CodigoSelecao.COLOMBIA, CodigoSelecao.PORTUGAL, 0, 0, "2026-06-27 20:30", CodigoEstadios.MIAMI);

        // GRUPO L
        inserir(db, 12, CodigoSelecao.INGLATERRA, CodigoSelecao.CROACIA, 4, 2, "2026-06-17 17:00", CodigoEstadios.DALLAS);
        inserir(db, 12, CodigoSelecao.GANA, CodigoSelecao.PANAMA, 1, 0, "2026-06-17 20:00", CodigoEstadios.TORONTO);
        inserir(db, 12, CodigoSelecao.INGLATERRA, CodigoSelecao.GANA, 0, 0, "2026-06-23 17:00", CodigoEstadios.BOSTON);
        inserir(db, 12, CodigoSelecao.PANAMA, CodigoSelecao.CROACIA, 0, 1, "2026-06-23 20:00", CodigoEstadios.TORONTO);
        inserir(db, 12, CodigoSelecao.CROACIA, CodigoSelecao.GANA, 2, 1, "2026-06-27 18:00", CodigoEstadios.FILADELFIA);
        inserir(db, 12, CodigoSelecao.PANAMA, CodigoSelecao.INGLATERRA, 0, 2, "2026-06-27 18:00", CodigoEstadios.NOVA_YORK);
    }

    private static void inserir(SQLiteDatabase db, int idGrupo, CodigoSelecao s1, CodigoSelecao s2, int g1, int g2, String data, CodigoEstadios estadio) {
        String subQueryS1 = "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s1.getValor() + ")";
        String subQueryS2 = "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + s2.getValor() + ")";
        db.execSQL("INSERT INTO Partidas (id_grupo, id_selecao1, id_selecao2, gols_selecao1, gols_selecao2, data_hora, id_estadio, status) " +
                "VALUES (" + idGrupo + ", " + subQueryS1 + ", " + subQueryS2 + ", " + g1 + ", " + g2 + ", '" + data + "', " +
                "(SELECT id FROM Estadios WHERE codigo_estadio_enum = " + estadio.getValor() + "), 'FT');");
    }
}
