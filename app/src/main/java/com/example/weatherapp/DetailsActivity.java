package com.example.weatherapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.weatherapp.databinding.ActivityDetailsBinding;

import java.util.ArrayList;
import java.util.List;

public class DetailsActivity extends AppCompatActivity {

    private ActivityDetailsBinding binding;
    private WeatherMetricAdapter adapter;
    private List<WeatherMetric> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        list = new ArrayList<>();
        adapter = new WeatherMetricAdapter(list);

        binding.recyclerViewDetails.setAdapter(adapter);
        binding.recyclerViewDetails.setHasFixedSize(true);

        GridLayoutManager grid = new GridLayoutManager(this, 2);

        grid.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                return list.get(position).getType() == WeatherMetric.TYPE_HEADER ? 2 : 1;
            }
        });

        binding.recyclerViewDetails.setLayoutManager(grid);

        loadData();


        binding.btnBack.setOnClickListener(v -> finish());
    }

    private void loadData() {

        WeatherResponse weather =
                (WeatherResponse) getIntent().getSerializableExtra("weather");

        if (weather == null ||
                weather.getMain() == null ||
                weather.getWind() == null ||
                weather.getSys() == null ||
                weather.getCoord() == null) {
            finish();
            return;
        }

        list.clear();


        list.add(new WeatherMetric(WeatherMetric.TYPE_HEADER, "🌡 Основные", "", 0));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Температура",
                Math.round(weather.getMain().getTemp()) + "°C", R.drawable.ic_temperature));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Ощущается",
                Math.round(weather.getMain().getFeelsLike()) + "°C", R.drawable.ic_feels));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Мин/Макс",
                Math.round(weather.getMain().getTempMin()) + "°C / " +
                        Math.round(weather.getMain().getTempMax()) + "°C",
                R.drawable.ic_temperature));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Облачность",
                safeInt(weather.getClouds() != null ? weather.getClouds().getAll() : 0) + "%", R.drawable.ic_cloud));


        list.add(new WeatherMetric(WeatherMetric.TYPE_HEADER, "🌬 Ветер", "", 0));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Скорость",
                weather.getWind().getSpeed() + " м/с", R.drawable.ic_wind));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Направление",
                getWindDirection(weather.getWind().getDeg()), R.drawable.ic_direction));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Порывы",
                weather.getWind().getGust() + " м/с", R.drawable.ic_wind));


        list.add(new WeatherMetric(WeatherMetric.TYPE_HEADER, "🌫 Атмосфера", "", 0));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Влажность",
                weather.getMain().getHumidity() + "%", R.drawable.ic_humidity));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Давление",
                weather.getMain().getPressure() + " гПа", R.drawable.ic_pressure));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Давление мм",
                Math.round(weather.getMain().getPressure() * 0.75006) + " мм", R.drawable.ic_pressure));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Видимость",
                weather.getVisibility() / 1000 + " км", R.drawable.ic_visibility));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Видимость (м)",
                weather.getVisibility() + " м", R.drawable.ic_visibility));


        list.add(new WeatherMetric(WeatherMetric.TYPE_HEADER, "☀️ Солнце", "", 0));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Восход",
                formatTime(weather.getSys().getSunrise()), R.drawable.ic_temperature));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Закат",
                formatTime(weather.getSys().getSunset()), R.drawable.ic_temperature));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Длина дня",
                calcDayLength(weather.getSys().getSunrise(), weather.getSys().getSunset()),
                R.drawable.ic_time));


        list.add(new WeatherMetric(WeatherMetric.TYPE_HEADER, "📍 Дополнительно", "", 0));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Координаты",
                weather.getCoord().getLat() + ", " + weather.getCoord().getLon(),
                R.drawable.ic_location));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Обновление",
                formatTime(weather.getDt()), R.drawable.ic_time));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Часовой пояс",
                "UTC " + (weather.getTimezone() / 3600),
                R.drawable.ic_time));

        adapter.updateData(list);
    }

    private String formatTime(long unix) {
        java.text.SimpleDateFormat sdf =
                new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault());
        return sdf.format(new java.util.Date(unix * 1000));
    }

    private String calcDayLength(long sunrise, long sunset) {
        long diff = sunset - sunrise;
        long hours = diff / 3600;
        long minutes = (diff % 3600) / 60;
        return hours + "ч " + minutes + "м";
    }

    private String getWindDirection(int degrees) {
        if (degrees >= 337 || degrees < 22) return "С";
        if (degrees < 67) return "СВ";
        if (degrees < 112) return "В";
        if (degrees < 157) return "ЮВ";
        if (degrees < 202) return "Ю";
        if (degrees < 247) return "ЮЗ";
        if (degrees < 292) return "З";
        return "СЗ";
    }

    private int safeInt(int value) {
        return Math.max(value, 0);
    }
}