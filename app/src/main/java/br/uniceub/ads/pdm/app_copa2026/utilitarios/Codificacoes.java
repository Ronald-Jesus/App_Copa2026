package br.uniceub.ads.pdm.app_copa2026.utilitarios;

public class Codificacoes {

    public enum CodigoEstadios {
        ATLANTA(1),
        BOSTON(2),
        DALLAS(3),
        HOUSTON(4),
        KANSAS(5),
        MIAMI(6),
        NOVA_YORK(7),
        FILADELFIA(8),
        SAN_FRANCISCO(9),
        SEATTLE(10),
        TORONTO(11),
        VANCOUVER(12),
        CIDADE_MEXICO(13),
        GUADALAJARA(14),
        MONTERREY(15),
        LOS_ANGELES(16);

        private final int valor;
        CodigoEstadios(int valor) { this.valor = valor; }
        public int getValor() { return valor; }
    }

    public enum CodigoLingua {
        PORTUGUES(1),
        INGLES(2),
        ESPANHOL(3),
        FRANCES(4),
        ALEMAO(5),
        RUSSO(6),
        ITALIANO(7),
        JAPONES(8);


        private final int valor;
        CodigoLingua(int valor) { this.valor = valor; }
        public int getValor() { return valor; }
    }

    public enum CodigoSelecao {

        MEXICO(1),
        AFRICA_DO_SUL(2),
        COREIA_DO_SUL(3),
        REPUBLICA_TCHECA(4),

        CANADA(5),
        BOSNIA(6),
        CATAR(7),
        SUICA(8),

        BRASIL(9),
        MARROCOS(10),
        HAITI(11),
        ESCOCIA(12),

        ESTADOS_UNIDOS(13),
        PARAGUAI(14),
        AUSTRALIA(15),
        TURQUIA(16),

        ALEMANHA(17),
        CURACAU(18),
        COSTA_DO_MARFIM(19),
        EQUADOR(20),

        HOLANDA(21),
        JAPAO(22),
        SUECIA(23),
        TUNISIA(24),

        BELGICA(25),
        EGITO(26),
        IRA(27),
        NOVA_ZELANDIA(28),

        ESPANHA(29),
        CABO_VERDE(30),
        ARABIA_SAUDITA(31),
        URUGUAI(32),

        FRANCA(33),
        SENEGAL(34),
        IRAQUE(35),
        NORUEGA(36),

        ARGENTINA(37),
        ARGELIA(38),
        AUSTRIA(39),
        JORDANIA(40),

        PORTUGAL(41),
        RD_CONGO(42),
        UZBEQUISTAO(43),
        COLOMBIA(44),

        INGLATERRA(45),
        CROACIA(46),
        GANA(47),
        PANAMA(48);

        private final int valor;
        CodigoSelecao(int valor) { this.valor = valor; }
        public int getValor() { return valor; }
        public static CodigoSelecao fromInt(int i) {
            for (CodigoSelecao s : CodigoSelecao.values()) { if (s.getValor() == i) return s; }
            return null;
        }
    }
}