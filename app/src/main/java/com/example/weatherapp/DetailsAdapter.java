package com.example.weatherapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherapp.databinding.ItemDetailBinding;

import java.util.List;

public class DetailsAdapter extends RecyclerView.Adapter<DetailsAdapter.ViewHolder> {

    private final List<DetailItem> list;

    public DetailsAdapter(List<DetailItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemDetailBinding binding = ItemDetailBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DetailItem item = list.get(position);

        holder.binding.tvTitle.setText(item.getTitle());
        holder.binding.tvValue.setText(item.getValue());

        holder.binding.ivIcon.setImageResource(item.getIcon());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemDetailBinding binding;

        public ViewHolder(ItemDetailBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}