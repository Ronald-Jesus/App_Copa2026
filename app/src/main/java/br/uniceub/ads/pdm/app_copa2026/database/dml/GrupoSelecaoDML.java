package br.uniceub.ads.pdm.app_copa2026.database.dml;

import android.database.sqlite.SQLiteDatabase;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoSelecao;

public class GrupoSelecaoDML {

    public static void insert(SQLiteDatabase db) {
        // GRUPO A
        vincular(db, 1, CodigoSelecao.MEXICO, 9, 3, 3, 0, 0, 6, 0, 6);
        vincular(db, 1, CodigoSelecao.AFRICA_DO_SUL, 4, 3, 1, 1, 1, 2, 3, -1);
        vincular(db, 1, CodigoSelecao.COREIA_DO_SUL, 3, 3, 1, 0, 2, 2, 3, -1);
        vincular(db, 1, CodigoSelecao.REPUBLICA_TCHECA, 1, 3, 0, 1, 2, 2, 6, -4);

        // GRUPO B
        vincular(db, 2, CodigoSelecao.SUICA, 7, 3, 2, 1, 0, 7, 3, 4);
        vincular(db, 2, CodigoSelecao.CANADA, 4, 3, 1, 1, 1, 8, 3, 5);
        vincular(db, 2, CodigoSelecao.BOSNIA, 4, 3, 1, 1, 1, 5, 6, -1);
        vincular(db, 2, CodigoSelecao.CATAR, 1, 3, 0, 1, 2, 2, 10, -8);

        // GRUPO C
        vincular(db, 3, CodigoSelecao.BRASIL, 7, 3, 2, 1, 0, 7, 1, 6);
        vincular(db, 3, CodigoSelecao.MARROCOS, 7, 3, 2, 1, 0, 6, 3, 3);
        vincular(db, 3, CodigoSelecao.ESCOCIA, 3, 3, 1, 0, 2, 1, 4, -3);
        vincular(db, 3, CodigoSelecao.HAITI, 0, 3, 0, 0, 3, 2, 8, -6);

        // GRUPO D
        vincular(db, 4, CodigoSelecao.ESTADOS_UNIDOS, 6, 3, 2, 0, 1, 8, 4, 4);
        vincular(db, 4, CodigoSelecao.AUSTRALIA, 4, 3, 1, 1, 1, 2, 2, 0);
        vincular(db, 4, CodigoSelecao.PARAGUAI, 4, 3, 1, 1, 1, 2, 4, -2);
        vincular(db, 4, CodigoSelecao.TURQUIA, 3, 3, 1, 0, 2, 3, 5, -2);

        // GRUPO E
        vincular(db, 5, CodigoSelecao.ALEMANHA, 6, 3, 2, 0, 1, 10, 4, 6);
        vincular(db, 5, CodigoSelecao.COSTA_DO_MARFIM, 6, 3, 2, 0, 1, 4, 2, 2);
        vincular(db, 5, CodigoSelecao.EQUADOR, 4, 3, 1, 1, 1, 2, 2, 0);
        vincular(db, 5, CodigoSelecao.CURACAU, 1, 3, 0, 1, 2, 1, 9, -8);

        // GRUPO F
        vincular(db, 6, CodigoSelecao.HOLANDA, 7, 3, 2, 1, 0, 10, 4, 6);
        vincular(db, 6, CodigoSelecao.JAPAO, 5, 3, 1, 2, 0, 7, 3, 4);
        vincular(db, 6, CodigoSelecao.SUECIA, 4, 3, 1, 1, 1, 7, 7, 0);
        vincular(db, 6, CodigoSelecao.TUNISIA, 0, 3, 0, 0, 3, 2, 12, -10);

        // GRUPO G
        vincular(db, 7, CodigoSelecao.BELGICA, 5, 3, 1, 2, 0, 6, 2, 4);
        vincular(db, 7, CodigoSelecao.EGITO, 5, 3, 1, 2, 0, 5, 3, 2);
        vincular(db, 7, CodigoSelecao.IRA, 3, 3, 0, 3, 0, 3, 3, 0);
        vincular(db, 7, CodigoSelecao.NOVA_ZELANDIA, 1, 3, 0, 1, 2, 4, 10, -6);

        // GRUPO H
        vincular(db, 8, CodigoSelecao.ESPANHA, 7, 3, 2, 1, 0, 5, 0, 5);
        vincular(db, 8, CodigoSelecao.CABO_VERDE, 3, 3, 0, 3, 0, 2, 2, 0);
        vincular(db, 8, CodigoSelecao.URUGUAI, 2, 3, 0, 2, 1, 3, 4, -1);
        vincular(db, 8, CodigoSelecao.ARABIA_SAUDITA, 2, 3, 0, 2, 1, 1, 5, -4);

        // GRUPO I
        vincular(db, 9, CodigoSelecao.FRANCA, 9, 3, 3, 0, 0, 10, 2, 8);
        vincular(db, 9, CodigoSelecao.NORUEGA, 6, 3, 2, 0, 1, 8, 7, 1);
        vincular(db, 9, CodigoSelecao.SENEGAL, 3, 3, 1, 0, 2, 8, 6, 2);
        vincular(db, 9, CodigoSelecao.IRAQUE, 0, 3, 0, 0, 3, 1, 12, -11);

        // GRUPO J
        vincular(db, 10, CodigoSelecao.ARGENTINA, 9, 3, 3, 0, 0, 8, 1, 7);
        vincular(db, 10, CodigoSelecao.AUSTRIA, 4, 3, 1, 1, 1, 6, 6, 0);
        vincular(db, 10, CodigoSelecao.ARGELIA, 4, 3, 1, 1, 1, 5, 7, -2);
        vincular(db, 10, CodigoSelecao.JORDANIA, 0, 3, 0, 0, 3, 3, 8, -5);

        // GRUPO K
        vincular(db, 11, CodigoSelecao.COLOMBIA, 7, 3, 2, 1, 0, 4, 1, 3);
        vincular(db, 11, CodigoSelecao.PORTUGAL, 5, 3, 1, 2, 0, 6, 1, 5);
        vincular(db, 11, CodigoSelecao.RD_CONGO, 4, 3, 1, 1, 1, 4, 3, 1);
        vincular(db, 11, CodigoSelecao.UZBEQUISTAO, 0, 3, 0, 0, 3, 2, 11, -9);

        // GRUPO L
        vincular(db, 12, CodigoSelecao.INGLATERRA, 7, 3, 2, 1, 0, 6, 2, 4);
        vincular(db, 12, CodigoSelecao.CROACIA, 6, 3, 2, 0, 1, 5, 5, 0);
        vincular(db, 12, CodigoSelecao.GANA, 4, 3, 1, 1, 1, 2, 2, 0);
        vincular(db, 12, CodigoSelecao.PANAMA, 0, 3, 0, 0, 3, 0, 4, -4);
    }

    private static void vincular(SQLiteDatabase db, int idGrupo, CodigoSelecao selecao,
                                 int p, int j, int v, int e, int d, int gp, int gc, int sg) {

        String subQuerySelecaoId = "(SELECT id FROM Selecoes WHERE codigo_selecao_enum = " + selecao.getValor() + ")";

        db.execSQL("INSERT INTO Grupo_Selecao (id_grupo, id_selecao, pontos, jogos, vitorias, empates, derrotas, gols_pro, gols_contra, saldo_gols) " +
                "VALUES (" + idGrupo + ", " + subQuerySelecaoId + ", " + p + ", " + j + ", " + v + ", " + e + ", " + d + ", " + gp + ", " + gc + ", " + sg + ");");
    }
}