package com.example.weatherapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.weatherapp.databinding.ItemWeatherDetailBinding;

import java.util.List;

public class WeatherDetailAdapter extends RecyclerView.Adapter<WeatherDetailAdapter.ViewHolder> {

    private final List<WeatherDetail> list;

    public WeatherDetailAdapter(List<WeatherDetail> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemWeatherDetailBinding binding =
                ItemWeatherDetailBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                );

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        WeatherDetail item = list.get(position);

        holder.binding.tvTitle.setText(item.getTitle());
        holder.binding.tvValue.setText(item.getValue());

        Glide.with(holder.itemView.getContext())
                .load(item.getIcon())
                .into(holder.binding.ivIcon);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemWeatherDetailBinding binding;

        public ViewHolder(ItemWeatherDetailBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}