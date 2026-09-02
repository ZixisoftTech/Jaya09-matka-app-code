package com.rkkalyan.app.ui.home.fragment.choosemarket.fullsangam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemFullSangamBidRowBinding;
import com.rkkalyan.app.ui.home.fragment.choosemarket.fullsangam.model.FullSangamBidItem;

import java.util.List;

public class FullSangamBidAdapter extends RecyclerView.Adapter<FullSangamBidAdapter.ViewHolder> {

    public interface OnItemDeleteListener {
        void onDeleteClick(int position);
    }

    private final List<FullSangamBidItem> itemList;
    private final OnItemDeleteListener deleteListener;

    public FullSangamBidAdapter(List<FullSangamBidItem> itemList, OnItemDeleteListener deleteListener) {
        this.itemList = itemList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFullSangamBidRowBinding binding = ItemFullSangamBidRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FullSangamBidItem item = itemList.get(position);
        holder.binding.openPanaTextView.setText(item.getOpenPana());
        holder.binding.closePanaTextView.setText(item.getClosePana());
        holder.binding.pointsTextView.setText(item.getPoints());

        holder.binding.deleteImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int adapterPos = holder.getAdapterPosition();
                if (adapterPos != RecyclerView.NO_POSITION && deleteListener != null) {
                    deleteListener.onDeleteClick(adapterPos);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList != null ? itemList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemFullSangamBidRowBinding binding;

        public ViewHolder(@NonNull ItemFullSangamBidRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
