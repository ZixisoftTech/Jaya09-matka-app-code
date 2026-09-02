package com.rkkalyan.app.ui.home.fragment.choosemarket.halfsangam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemHalfSangamBidRowBinding;
import com.rkkalyan.app.ui.home.fragment.choosemarket.halfsangam.model.HalfSangamBidItem;

import java.util.List;

public class HalfSangamBidAdapter extends RecyclerView.Adapter<HalfSangamBidAdapter.ViewHolder> {

    public interface OnItemDeleteListener {
        void onDeleteClick(int position);
    }

    private final List<HalfSangamBidItem> itemList;
    private final OnItemDeleteListener deleteListener;

    public HalfSangamBidAdapter(List<HalfSangamBidItem> itemList, OnItemDeleteListener deleteListener) {
        this.itemList = itemList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemHalfSangamBidRowBinding binding = ItemHalfSangamBidRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HalfSangamBidItem item = itemList.get(position);
        holder.binding.panaTextView.setText(item.getPana());
        holder.binding.digitTextView.setText(item.getDigit());
        holder.binding.pointsTextView.setText(item.getPoints());
        holder.binding.gameTypeTextView.setText(item.getGameType());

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
        final ItemHalfSangamBidRowBinding binding;

        public ViewHolder(@NonNull ItemHalfSangamBidRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
