package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.R;
import br.uniceub.ads.pdm.app_copa2026.pojo.TeamPojo;

public class TeamAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    private List<Object> items = new ArrayList<>();
    private OnTeamClickListener listener;

    public interface OnTeamClickListener {
        void onTeamClick(TeamPojo team);
    }

    public TeamAdapter(List<TeamPojo> teams, OnTeamClickListener listener) {
        this.listener = listener;
        processTeams(teams);
    }

    private void processTeams(List<TeamPojo> teams) {
        items.clear();
        String currentFed = "";
        int fedCount = 0;
        int headerPos = -1;

        for (TeamPojo team : teams) {
            if (!team.getFederation().equals(currentFed)) {
                currentFed = team.getFederation();
                headerPos = items.size();
                items.add(new Header(currentFed, 0));
                fedCount = 0;
            }
            items.add(team);
            fedCount++;
            ((Header)items.get(headerPos)).count = fedCount;
        }
    }

    public void updateList(List<TeamPojo> newList) {
        processTeams(newList);
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position) instanceof Header ? TYPE_HEADER : TYPE_ITEM;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_federation_header, parent, false);
            return new HeaderViewHolder(v);
        } else {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_team, parent, false);
            return new ItemViewHolder(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderViewHolder) {
            Header header = (Header) items.get(position);
            HeaderViewHolder hvh = (HeaderViewHolder) holder;
            hvh.tvName.setText(header.name);
            hvh.tvCount.setText(String.format(hvh.itemView.getContext().getString(R.string.label_teams_count), header.count));
        } else {
            TeamPojo team = (TeamPojo) items.get(position);
            ItemViewHolder ivh = (ItemViewHolder) holder;
            Context ctx = ivh.itemView.getContext();

            ivh.tvName.setText(team.getName());
            ivh.tvNickname.setText(team.getNickname());
            ivh.tvRank.setText(team.getRank());

            int flagRes = ctx.getResources().getIdentifier(team.getFlag(), "drawable", ctx.getPackageName());
            ivh.imgFlag.setImageResource(flagRes != 0 ? flagRes : R.drawable.ic_logo_2);

            ivh.itemView.setOnClickListener(v -> listener.onTeamClick(team));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Header {
        String name;
        int count;
        Header(String name, int count) { this.name = name; this.count = count; }
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCount;
        HeaderViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tv_federation_name);
            tvCount = v.findViewById(R.id.tv_team_count);
        }
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView imgFlag;
        TextView tvName, tvNickname, tvRank;
        ItemViewHolder(View v) {
            super(v);
            imgFlag = v.findViewById(R.id.img_team_flag);
            tvName = v.findViewById(R.id.tv_team_name);
            tvNickname = v.findViewById(R.id.tv_team_nickname);
            tvRank = v.findViewById(R.id.tv_team_rank);
        }
    }
}
