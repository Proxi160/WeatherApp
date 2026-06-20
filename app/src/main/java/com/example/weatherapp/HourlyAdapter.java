package com.example.weatherapp;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;
public class HourlyAdapter extends RecyclerView.Adapter<HourlyAdapter.VH> {

    private List<ForecastResponse.ForecastItem> list;

    public HourlyAdapter(List<ForecastResponse.ForecastItem> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hourly, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {

        ForecastResponse.ForecastItem item = list.get(pos);

        String time = item.getDtTxt().split(" ")[1].substring(0,5);

        h.tvTime.setText(time);
        h.tvTemp.setText(Math.round(item.getMain().getTemp()) + "°C");

        Glide.with(h.itemView.getContext())
                .load("https://openweathermap.org/img/wn/"
                        + item.getWeather().get(0).getIcon()
                        + "@2x.png")
                .into(h.ivIcon);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        TextView tvTime, tvTemp;
        ImageView ivIcon;

        VH(View v) {
            super(v);
            tvTime = v.findViewById(R.id.tvTime);
            tvTemp = v.findViewById(R.id.tvTemp);
            ivIcon = v.findViewById(R.id.ivIcon);
        }
    }
}
