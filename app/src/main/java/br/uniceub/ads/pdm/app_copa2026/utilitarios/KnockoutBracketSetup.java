package br.uniceub.ads.pdm.app_copa2026.utilitarios;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import br.uniceub.ads.pdm.app_copa2026.R;

/**
 * Helper para configurar a tela de Mata-mata (Knockout Stage).
 */
public class KnockoutBracketSetup {

    public static void setupRightToLeftConnectors(View root) {
        int[] connectorIdsLadoB = {
                R.id.connector_b_1_1,
                R.id.connector_b_1_2,
                R.id.connector_b_1_3,
                R.id.connector_b_1_4,
                R.id.connector_b_2_1,
                R.id.connector_b_2_2,
                R.id.connector_b_3_1
        };

        for (int id : connectorIdsLadoB) {
            NeonBracketConnectorView connector = root.findViewById(id);
            if (connector != null) {
                connector.setRightToLeft(true);
            }
        }
    }

    public static void setupRound32Teams(View root) {

        // ---------- CHAVE A (Usando Siglas para manter bandeiras grandes) ----------
        setCard(root, R.id.card_a_1_1, "GER", R.drawable.ic_alemanha, "PAR", R.drawable.ic_paraguai);
        setCard(root, R.id.card_a_1_2, "FRA", R.drawable.ic_franca, "SWE", R.drawable.ic_suecia);
        setCard(root, R.id.card_a_1_3, "RSA", R.drawable.ic_africa_do_sul, "CAN", R.drawable.ic_canada);
        setCard(root, R.id.card_a_1_4, "NED", R.drawable.ic_holanda, "MAR", R.drawable.ic_marrocos);
        setCard(root, R.id.card_a_1_5, "POR", R.drawable.ic_portugal, "CRO", R.drawable.ic_croacia);
        setCard(root, R.id.card_a_1_6, "ESP", R.drawable.ic_espanha, "AUT", R.drawable.ic_austria);
        setCard(root, R.id.card_a_1_7, "USA", R.drawable.ic_estados_unidos, "BIH", R.drawable.ic_bosnia);
        setCard(root, R.id.card_a_1_8, "BEL", R.drawable.ic_belgica, "SEN", R.drawable.ic_senegal);

        // ---------- CHAVE B ----------
        setCard(root, R.id.card_b_1_1, "BRA", R.drawable.ic_brasil, "JPN", R.drawable.ic_japao);
        setCard(root, R.id.card_b_1_2, "CIV", R.drawable.ic_costa_do_marfim, "NOR", R.drawable.ic_noruega);
        setCard(root, R.id.card_b_1_3, "MEX", R.drawable.ic_mexico, "ECU", R.drawable.ic_equador);
        setCard(root, R.id.card_b_1_4, "ENG", R.drawable.ic_inglaterra, "COD", R.drawable.ic_rd_congo);
        setCard(root, R.id.card_b_1_5, "ARG", R.drawable.ic_argentina, "CPV", R.drawable.ic_cabo_verde);
        setCard(root, R.id.card_b_1_6, "AUS", R.drawable.ic_australia, "EGY", R.drawable.ic_egito);
        setCard(root, R.id.card_b_1_7, "SUI", R.drawable.ic_suica, "ALG", R.drawable.ic_argelia);
        setCard(root, R.id.card_b_1_8, "COL", R.drawable.ic_colombia, "GHA", R.drawable.ic_gana);
    }

    private static void setCard(View root, int cardId,
                                 String team1Name, int team1FlagRes,
                                 String team2Name, int team2FlagRes) {
        View card = root.findViewById(cardId);
        if (card == null) return;

        TextView tvTeam1 = card.findViewById(R.id.tv_team1);
        ImageView imgFlag1 = card.findViewById(R.id.img_flag1);
        TextView tvTeam2 = card.findViewById(R.id.tv_team2);
        ImageView imgFlag2 = card.findViewById(R.id.img_flag2);
        TextView tvScore1 = card.findViewById(R.id.tv_score1);
        TextView tvScore2 = card.findViewById(R.id.tv_score2);

        if (tvTeam1 != null) tvTeam1.setText(team1Name);
        if (imgFlag1 != null) {
            imgFlag1.setImageResource(team1FlagRes);
            imgFlag1.setVisibility(View.VISIBLE);
        }
        if (tvTeam2 != null) tvTeam2.setText(team2Name);
        if (imgFlag2 != null) {
            imgFlag2.setImageResource(team2FlagRes);
            imgFlag2.setVisibility(View.VISIBLE);
        }
        // Inicia com "-" para manter o visual limpo enquanto carrega
        if (tvScore1 != null) tvScore1.setText("-");
        if (tvScore2 != null) tvScore2.setText("-");
    }
}
