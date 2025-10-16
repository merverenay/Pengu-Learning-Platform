package com.example.pengu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChosenTimeSlotAdapter extends RecyclerView.Adapter<ChosenTimeSlotAdapter.ChosenTimeSlotViewHolder> {
    private List<TimeSlot> chosenTimeSlots;

    public ChosenTimeSlotAdapter(List<TimeSlot> chosenTimeSlots) {
        this.chosenTimeSlots = chosenTimeSlots;
    }

    @NonNull
    @Override
    public ChosenTimeSlotViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.chosen_timeslots_item, parent, false);
        return new ChosenTimeSlotViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChosenTimeSlotViewHolder holder, int position) {
        TimeSlot timeSlot = chosenTimeSlots.get(position);
        holder.bind(timeSlot);
    }

    @Override
    public int getItemCount() {
        if (chosenTimeSlots != null) {
            return chosenTimeSlots.size();
        } else {
            return 0; // Or return a default value depending on your requirements
        }
    }



    static class ChosenTimeSlotViewHolder extends RecyclerView.ViewHolder {
        TextView dateTextView;
        TextView timeTextView;

        ChosenTimeSlotViewHolder(@NonNull View itemView) {
            super(itemView);
            dateTextView = itemView.findViewById(R.id.startTime);
            timeTextView = itemView.findViewById(R.id.endTime);
        }

        void bind(TimeSlot timeSlot) {
            dateTextView.setText(timeSlot.getDate());
            String timeRange = timeSlot.getStartTime() + " - " + timeSlot.getEndTime();
            timeTextView.setText(timeRange);
        }
    }
}
