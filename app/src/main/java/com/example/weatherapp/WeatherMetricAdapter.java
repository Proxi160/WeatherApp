package com.example.weatherapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherapp.databinding.ItemWeatherHeaderBinding;
import com.example.weatherapp.databinding.ItemWeatherMetricBinding;

import java.util.ArrayList;
import java.util.List;

public class WeatherMetricAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<WeatherMetric> list;

    public WeatherMetricAdapter(List<WeatherMetric> list) {
        this.list = list;
    }

    @Override
    public int getItemViewType(int position) {
        return list.get(position).getType();
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == WeatherMetric.TYPE_HEADER) {

            ItemWeatherHeaderBinding binding =
                    ItemWeatherHeaderBinding.inflate(
                            LayoutInflater.from(parent.getContext()),
                            parent,
                            false
                    );

            return new HeaderVH(binding);
        }

        ItemWeatherMetricBinding binding =
                ItemWeatherMetricBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                );

        return new ItemVH(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        WeatherMetric item = list.get(position);

        if (holder instanceof HeaderVH) {

            HeaderVH h = (HeaderVH) holder;
            h.binding.tvHeader.setText(item.getTitle());

        } else {

            ItemVH h = (ItemVH) holder;
            h.binding.tvTitle.setText(item.getTitle());
            h.binding.tvValue.setText(item.getValue());
            h.binding.ivIcon.setImageResource(item.getIcon());
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void updateData(List<WeatherMetric> newList) {
        list = new ArrayList<>(newList);
        notifyDataSetChanged();
    }


    static class ItemVH extends RecyclerView.ViewHolder {

        ItemWeatherMetricBinding binding;

        ItemVH(ItemWeatherMetricBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }

    static class HeaderVH extends RecyclerView.ViewHolder {

        ItemWeatherHeaderBinding binding;

        HeaderVH(ItemWeatherHeaderBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}