package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.R;
import br.uniceub.ads.pdm.app_copa2026.pojo.PlayerPojo;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {

    private List<PlayerPojo> players;

    public PlayerAdapter(List<PlayerPojo> players) {
        this.players = players;
    }

    public void updateList(List<PlayerPojo> newList) {
        this.players = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_player, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PlayerPojo player = players.get(position);
        holder.tvNumber.setText(String.valueOf(player.getNumber()));
        holder.tvName.setText(player.getName());
        holder.tvClub.setText(player.getClub());
        holder.imgPhoto.setImageResource(R.drawable.ic_profile_top);
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumber, tvName, tvClub;
        ImageView imgPhoto;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNumber = itemView.findViewById(R.id.tv_player_number);
            tvName = itemView.findViewById(R.id.tv_player_name);
            tvClub = itemView.findViewById(R.id.tv_player_club);
            imgPhoto = itemView.findViewById(R.id.img_player_photo);
        }
    }
}
