package com.example.weatherapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.weatherapp.databinding.ItemWeatherDayBinding;

import java.util.List;

public class WeatherAdapter extends RecyclerView.Adapter<WeatherAdapter.ViewHolder> {

    private final List<WeatherDay> weatherDays;

    public WeatherAdapter(List<WeatherDay> weatherDays) {
        this.weatherDays = weatherDays;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        ItemWeatherDayBinding binding = ItemWeatherDayBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        WeatherDay weatherDay = weatherDays.get(position);

        holder.binding.tvDay.setText(weatherDay.getDay());

        holder.binding.tvTemperature.setText(
                Math.round(weatherDay.getTemperature()) + "°C"
        );

        Glide.with(holder.itemView.getContext())
                .load("https://openweathermap.org/img/wn/"
                        + weatherDay.getIcon()
                        + "@2x.png")
                .into(holder.binding.ivIcon);
    }

    @Override
    public int getItemCount() {
        return weatherDays.size();
    }

    

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemWeatherDayBinding binding;

        public ViewHolder(ItemWeatherDayBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}