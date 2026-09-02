package com.rkkalyan.app.ui.home.fragment.choosemarket.triplepanna.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rkkalyan.app.databinding.ItemTriplePanaBidRowBinding;
import com.rkkalyan.app.ui.home.fragment.choosemarket.triplepanna.model.TriplePanaBidItem;

import java.util.List;

public class TriplePanaBidAdapter extends RecyclerView.Adapter<TriplePanaBidAdapter.ViewHolder> {

    public interface OnItemDeleteListener {
        void onDeleteClick(int position);
    }

    private final List<TriplePanaBidItem> itemList;
    private final OnItemDeleteListener deleteListener;

    public TriplePanaBidAdapter(List<TriplePanaBidItem> itemList, OnItemDeleteListener deleteListener) {
        this.itemList = itemList;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTriplePanaBidRowBinding binding = ItemTriplePanaBidRowBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TriplePanaBidItem item = itemList.get(position);
        holder.binding.panaDigitTextView.setText(item.getPanaDigit());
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
        final ItemTriplePanaBidRowBinding binding;

        public ViewHolder(@NonNull ItemTriplePanaBidRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
