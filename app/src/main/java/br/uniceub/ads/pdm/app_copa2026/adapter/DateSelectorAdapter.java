package br.uniceub.ads.pdm.app_copa2026.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import br.uniceub.ads.pdm.app_copa2026.R;
import br.uniceub.ads.pdm.app_copa2026.pojo.DateModel;

public class DateSelectorAdapter extends RecyclerView.Adapter<DateSelectorAdapter.DateViewHolder> {

    private List<DateModel> dateList;
    private int selectedPosition = -1; 
    private OnDateClickListener listener;

    public interface OnDateClickListener {
        void onDateClick(String fullDate);
    }

    public DateSelectorAdapter(List<DateModel> dateList, OnDateClickListener listener) {
        this.dateList = dateList;
        this.listener = listener;
    }

    public int setSelectedDay(String fullDate) {
        int previousSelected = selectedPosition;
        for (int i = 0; i < dateList.size(); i++) {
            if (dateList.get(i).getFullDate().equals(fullDate)) {
                selectedPosition = i;
                if (previousSelected != -1) notifyItemChanged(previousSelected);
                notifyItemChanged(selectedPosition);
                return i;
            }
        }
        return -1;
    }

    @NonNull
    @Override
    public DateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_date_selector, parent, false);
        return new DateViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DateViewHolder holder, int position) {
        DateModel date = dateList.get(position);
        holder.tvDayName.setText(date.getDayName());
        holder.tvDayNumber.setText(date.getDayNumber());

        if (position == selectedPosition) {
            holder.itemView.setBackgroundResource(R.drawable.bg_date_selected);
            holder.tvDayName.setTextColor(Color.BLACK);
            holder.tvDayNumber.setTextColor(Color.BLACK);
        } else {
            holder.itemView.setBackgroundResource(R.drawable.bg_home_card);
            holder.tvDayName.setTextColor(Color.parseColor("#8E9BAE"));
            holder.tvDayNumber.setTextColor(Color.WHITE);
        }

        holder.itemView.setOnClickListener(v -> {
            int previousSelected = selectedPosition;
            selectedPosition = holder.getBindingAdapterPosition();
            notifyItemChanged(previousSelected);
            notifyItemChanged(selectedPosition);
            
            if (listener != null) {
                listener.onDateClick(date.getFullDate());
            }
        });
    }

    @Override
    public int getItemCount() {
        return dateList.size();
    }

    static class DateViewHolder extends RecyclerView.ViewHolder {
        TextView tvDayName, tvDayNumber;

        public DateViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDayName = itemView.findViewById(R.id.tv_day_name);
            tvDayNumber = itemView.findViewById(R.id.tv_day_number);
        }
    }
}