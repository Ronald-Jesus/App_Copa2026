package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONObject;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import br.uniceub.ads.pdm.app_copa2026.R;

public class StadiumListAdapter extends RecyclerView.Adapter<StadiumListAdapter.ViewHolder> {

    private final List<JSONObject> stadiumList;
    private final OnStadiumClickListener listener;

    public interface OnStadiumClickListener {
        void onStadiumClick(int position);
    }

    public StadiumListAdapter(Context context, List<JSONObject> stadiumList, OnStadiumClickListener listener) {
        this.stadiumList = stadiumList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_stadium_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        JSONObject stadium = stadiumList.get(position);
        Context context = holder.itemView.getContext();

        try {
            holder.tvName.setText(stadium.getString("name"));
            holder.tvLocation.setText(stadium.getString("city") + ", " + stadium.getString("country"));
            
            int cap = stadium.getInt("capacity");
            // CORREÇÃO: Usando getString oficial para evitar o "null"
            String labelCapacity = context.getString(R.string.label_capacity);
            String capacityText = labelCapacity + " " + NumberFormat.getNumberInstance(Locale.US).format(cap);
            holder.tvCapacity.setText(capacityText);

            int resId = context.getResources().getIdentifier(stadium.getString("id"), "drawable", context.getPackageName());
            if (resId != 0) {
                holder.imgThumb.setImageResource(resId);
            }

            holder.itemView.setOnClickListener(v -> listener.onStadiumClick(position));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return stadiumList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgThumb;
        TextView tvName, tvLocation, tvCapacity;

        ViewHolder(View itemView) {
            super(itemView);
            imgThumb = itemView.findViewById(R.id.img_stadium_thumb);
            tvName = itemView.findViewById(R.id.tv_stadium_name);
            tvLocation = itemView.findViewById(R.id.tv_stadium_location);
            tvCapacity = itemView.findViewById(R.id.tv_stadium_capacity);
        }
    }
}
