package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Map;
import br.uniceub.ads.pdm.app_copa2026.R;
import br.uniceub.ads.pdm.app_copa2026.pojo.MatchDayItem;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.FavoritesManager;
import br.uniceub.ads.pdm.app_copa2026.utilitarios.LanguageManager;

public class MatchDayAdapter extends RecyclerView.Adapter<MatchDayAdapter.MatchViewHolder> {

    private List<MatchDayItem> matchList;
    private FavoritesManager favoritesManager;
    private LanguageManager languageManager;
    private Context context;

    public MatchDayAdapter(List<MatchDayItem> matchList) {
        this.matchList = matchList;
    }

    public void atualizarLista(List<MatchDayItem> novaLista) {
        this.matchList = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.item_match_card, parent, false);
        favoritesManager = new FavoritesManager(context);
        languageManager = LanguageManager.getInstance(context);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        MatchDayItem match = matchList.get(position);
        Map<String, String> t = languageManager.getTranslations(languageManager.getSelectedLanguage());

        holder.tvHomeName.setText(match.getSiglaTime1());
        holder.tvAwayName.setText(match.getSiglaTime2());
        
        String kickoffLabel = t.get("label_kickoff");
        String stadiumLabel = t.get("label_stadium");
        holder.tvMatchInfo.setText(kickoffLabel + ": " + match.getHorario() + "   " + stadiumLabel + ": " + match.getEstadioNome());

        String status = match.getStatusPartida();
        
        // MAPEAMENTO ESTREITO DE STATUS (LIVE, FINISHED, UPCOMING, TBD)
        if ("FT".equalsIgnoreCase(status) || "2".equals(status)) {
            holder.tvStatusBadge.setText(t.get("status_finished"));
            holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_status_finished);
            holder.tvTimeStatus.setText("FT");
            holder.tvScore.setText(match.getGolsTime1() + " - " + match.getGolsTime2());
            holder.cardContainer.setCardBackgroundColor(Color.parseColor("#16213E"));
        } else if ("NS".equalsIgnoreCase(status) || "TBD".equalsIgnoreCase(status) || status == null || status.isEmpty()) {
            holder.tvStatusBadge.setText(t.get("status_upcoming"));
            holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_status_upcoming);
            holder.tvTimeStatus.setText(status != null ? status : "NS");
            holder.tvScore.setText("-"); 
            holder.cardContainer.setCardBackgroundColor(Color.parseColor("#16213E"));
        } else {
            holder.tvStatusBadge.setText(t.get("status_live"));
            holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_status_live);
            holder.tvTimeStatus.setText(status.equals("HT") ? "HT" : status + "'");
            holder.tvScore.setText(match.getGolsTime1() + " - " + match.getGolsTime2());
            holder.cardContainer.setCardBackgroundColor(Color.parseColor("#1B3A68")); 
        }

        // Flags - Proteção contra bandeira nula (jogos TBD)
        if (match.getBandeiraTime1() != null && !match.getBandeiraTime1().isEmpty()) {
            int homeRes = context.getResources().getIdentifier(match.getBandeiraTime1(), "drawable", context.getPackageName());
            holder.imgHomeFlag.setImageResource(homeRes != 0 ? homeRes : R.drawable.ic_soccer_ball);
            holder.imgHomeFlag.setVisibility(View.VISIBLE);
        } else {
            holder.imgHomeFlag.setVisibility(View.INVISIBLE);
        }

        if (match.getBandeiraTime2() != null && !match.getBandeiraTime2().isEmpty()) {
            int awayRes = context.getResources().getIdentifier(match.getBandeiraTime2(), "drawable", context.getPackageName());
            holder.imgAwayFlag.setImageResource(awayRes != 0 ? awayRes : R.drawable.ic_soccer_ball);
            holder.imgAwayFlag.setVisibility(View.VISIBLE);
        } else {
            holder.imgAwayFlag.setVisibility(View.INVISIBLE);
        }

        // Favorites
        boolean isFav = favoritesManager.isFavorite(match.getSiglaTime1());
        if (isFav) {
            holder.imgFavorite.setImageResource(android.R.drawable.btn_star_big_on);
            holder.imgFavorite.setColorFilter(Color.parseColor("#D4AF37"));
        } else {
            holder.imgFavorite.setImageResource(android.R.drawable.btn_star_big_off);
            holder.imgFavorite.setColorFilter(Color.parseColor("#4DFFFFFF"));
        }

        holder.imgFavorite.setOnClickListener(v -> {
            if (match.getSiglaTime1() != null && !match.getSiglaTime1().equals("TBD")) {
                favoritesManager.toggleFavorite(match.getSiglaTime1());
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return matchList != null ? matchList.size() : 0;
    }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        CardView cardContainer;
        TextView tvStatusBadge, tvHomeName, tvAwayName, tvScore, tvTimeStatus, tvMatchInfo;
        ImageView imgHomeFlag, imgAwayFlag, imgFavorite;

        public MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            cardContainer = itemView.findViewById(R.id.card_match_container);
            tvStatusBadge = itemView.findViewById(R.id.tv_match_status_badge);
            tvHomeName = itemView.findViewById(R.id.tv_home_name);
            tvAwayName = itemView.findViewById(R.id.tv_away_name);
            tvScore = itemView.findViewById(R.id.tv_score_main);
            tvTimeStatus = itemView.findViewById(R.id.tv_match_time_status);
            tvMatchInfo = itemView.findViewById(R.id.tv_match_info);
            imgHomeFlag = itemView.findViewById(R.id.img_home_flag);
            imgAwayFlag = itemView.findViewById(R.id.img_away_flag);
            imgFavorite = itemView.findViewById(R.id.img_favorite);
        }
    }
}
