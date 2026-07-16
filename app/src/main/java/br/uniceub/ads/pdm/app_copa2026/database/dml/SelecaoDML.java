package br.uniceub.ads.pdm.app_copa2026.database.dml;

import android.database.sqlite.SQLiteDatabase;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.Codificacoes.CodigoSelecao;

public class SelecaoDML {
    public static void insert(SQLiteDatabase db) {
        // GRUPO A
        inserir(db, CodigoSelecao.MEXICO, "México", "MEX", "ic_mexico");
        inserir(db, CodigoSelecao.AFRICA_DO_SUL, "África do Sul", "RSA", "ic_africa_do_sul");
        inserir(db, CodigoSelecao.COREIA_DO_SUL, "Coreia do Sul", "KOR", "ic_coreia_do_sul");
        inserir(db, CodigoSelecao.REPUBLICA_TCHECA, "República Tcheca", "CZE", "ic_republica_tcheca");

        // GRUPO B
        inserir(db, CodigoSelecao.CANADA, "Canadá", "CAN", "ic_canada");
        inserir(db, CodigoSelecao.BOSNIA, "Bósnia e Herzegovina", "BIH", "ic_bosnia");
        inserir(db, CodigoSelecao.CATAR, "Catar", "QAT", "ic_catar");
        inserir(db, CodigoSelecao.SUICA, "Suíça", "SUI", "ic_suica");

        // GRUPO C
        inserir(db, CodigoSelecao.BRASIL, "Brasil", "BRA", "ic_brasil");
        inserir(db, CodigoSelecao.MARROCOS, "Marrocos", "MAR", "ic_marrocos");
        inserir(db, CodigoSelecao.HAITI, "Haiti", "HAI", "ic_haiti");
        inserir(db, CodigoSelecao.ESCOCIA, "Escócia", "SCO", "ic_escocia");

        // GRUPO D
        inserir(db, CodigoSelecao.ESTADOS_UNIDOS, "Estados Unidos", "USA", "ic_estados_unidos");
        inserir(db, CodigoSelecao.PARAGUAI, "Paraguai", "PAR", "ic_paraguai");
        inserir(db, CodigoSelecao.AUSTRALIA, "Austrália", "AUS", "ic_australia");
        inserir(db, CodigoSelecao.TURQUIA, "Turquia", "TUR", "ic_turquia");

        // GRUPO E
        inserir(db, CodigoSelecao.ALEMANHA, "Alemanha", "GER", "ic_alemanha");
        inserir(db, CodigoSelecao.CURACAU, "Curaçau", "CUW", "ic_curacau");
        inserir(db, CodigoSelecao.COSTA_DO_MARFIM, "Costa do Marfim", "CIV", "ic_costa_do_marfim");
        inserir(db, CodigoSelecao.EQUADOR, "Equador", "ECU", "ic_equador");

        // GRUPO F
        inserir(db, CodigoSelecao.HOLANDA, "Holanda", "NED", "ic_holanda");
        inserir(db, CodigoSelecao.JAPAO, "Japão", "JPN", "ic_japao");
        inserir(db, CodigoSelecao.SUECIA, "Suécia", "SWE", "ic_suecia");
        inserir(db, CodigoSelecao.TUNISIA, "Tunísia", "TUN", "ic_tunisia");

        // GRUPO G
        inserir(db, CodigoSelecao.BELGICA, "Bélgica", "BEL", "ic_belgica");
        inserir(db, CodigoSelecao.EGITO, "Egito", "EGY", "ic_egito");
        inserir(db, CodigoSelecao.IRA, "Irã", "IRN", "ic_ira");
        inserir(db, CodigoSelecao.NOVA_ZELANDIA, "Nova Zelândia", "NZL", "ic_nova_zelandia");

        // GRUPO H
        inserir(db, CodigoSelecao.ESPANHA, "Espanha", "ESP", "ic_espanha");
        inserir(db, CodigoSelecao.CABO_VERDE, "Cabo Verde", "CPV", "ic_cabo_verde");
        inserir(db, CodigoSelecao.ARABIA_SAUDITA, "Arábia Saudita", "KSA", "ic_arabia_saudita");
        inserir(db, CodigoSelecao.URUGUAI, "Uruguai", "URU", "ic_uruguai");

        // GRUPO I
        inserir(db, CodigoSelecao.FRANCA, "França", "FRA", "ic_franca");
        inserir(db, CodigoSelecao.SENEGAL, "Senegal", "SEN", "ic_senegal");
        inserir(db, CodigoSelecao.IRAQUE, "Iraque", "IRQ", "ic_iraque");
        inserir(db, CodigoSelecao.NORUEGA, "Noruega", "NOR", "ic_noruega");

        // GRUPO J
        inserir(db, CodigoSelecao.ARGENTINA, "Argentina", "ARG", "ic_argentina");
        inserir(db, CodigoSelecao.ARGELIA, "Argélia", "ALG", "ic_argelia");
        inserir(db, CodigoSelecao.AUSTRIA, "Áustria", "AUT", "ic_austria");
        inserir(db, CodigoSelecao.JORDANIA, "Jordânia", "JOR", "ic_jordania");

        // GRUPO K
        inserir(db, CodigoSelecao.PORTUGAL, "Portugal", "POR", "ic_portugal");
        inserir(db, CodigoSelecao.RD_CONGO, "RD Congo", "COD", "ic_rd_congo");
        inserir(db, CodigoSelecao.UZBEQUISTAO, "Uzbequistão", "UZB", "ic_uzbequistao");
        inserir(db, CodigoSelecao.COLOMBIA, "Colômbia", "COL", "ic_colombia");

        // GRUPO L
        inserir(db, CodigoSelecao.INGLATERRA, "Inglaterra", "ENG", "ic_inglaterra");
        inserir(db, CodigoSelecao.CROACIA, "Croácia", "CRO", "ic_croacia");
        inserir(db, CodigoSelecao.GANA, "Gana", "GHA", "ic_gana");
        inserir(db, CodigoSelecao.PANAMA, "Panamá", "PAN", "ic_panama");
    }

    private static void inserir(SQLiteDatabase db, CodigoSelecao codigo, String nome, String sigla, String escudo) {
        db.execSQL("INSERT INTO Selecoes (codigo_selecao_enum, nome, sigla, escudo) VALUES (" +
                codigo.getValor() + ", '" + nome + "', '" + sigla + "', '" + escudo + "');");
    }
}