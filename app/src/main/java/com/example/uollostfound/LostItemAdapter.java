package com.example.uollostfound;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LostItemAdapter extends RecyclerView.Adapter<LostItemAdapter.ViewHolder> {

    // Click listener from Lab Task 2
    public interface OnItemClickListener {
        void onItemClick(LostItem item);
    }

    private final List<LostItem> items;
    private final OnItemClickListener listener;

    public LostItemAdapter(List<LostItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lost, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final LostItem item = items.get(position);

        holder.tvItemName.setText(item.getItemName());
        holder.tvType.setText(item.getType() == null ? "" : item.getType().toUpperCase());
        holder.tvLocation.setText("Location: " + item.getLocation());
        holder.tvContact.setText("Contact: " + item.getContact());

        boolean returned = "Returned".equals(item.getStatus());
        if (returned) {
            holder.tvStatus.setText("Returned");
            holder.cardRoot.setCardBackgroundColor(Color.parseColor("#D9D9D9"));
        } else {
            holder.tvStatus.setText("Open");
            holder.cardRoot.setCardBackgroundColor(Color.WHITE);
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // Static inner ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardRoot;
        TextView tvItemName, tvType, tvLocation, tvContact, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardRoot = itemView.findViewById(R.id.cardRoot);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvType = itemView.findViewById(R.id.tvType);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvContact = itemView.findViewById(R.id.tvContact);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
