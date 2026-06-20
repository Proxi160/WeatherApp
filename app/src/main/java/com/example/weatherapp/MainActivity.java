package com.example.weatherapp;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;

import android.widget.Toast;
import androidx.annotation.NonNull;
import java.util.List;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.weatherapp.databinding.ActivityMainBinding;

import java.util.*;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "cf99753bdda7b0b13ec98a10680a17e9";
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;

    private ActivityMainBinding binding;

    private ApiService apiService;
    private LocationHelper locationHelper;

    private WeatherMetricAdapter metricsAdapter;
    private WeatherAdapter weatherAdapter;
    private HourlyAdapter hourlyAdapter;

    private WeatherResponse lastWeather;

    private final List<WeatherDay> weatherDayList = new ArrayList<>();
    private final List<ForecastResponse.ForecastItem> hourlyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        apiService = ApiClient.getClient().create(ApiService.class);
        locationHelper = new LocationHelper(this);

        setupRecyclerViews();
        checkLocationPermission();

        binding.btnRefresh.setOnClickListener(v -> {
            String city = binding.etCity.getText().toString().trim();
            if (!city.isEmpty()) loadWeather(city);
        });

        binding.btnDetails.setOnClickListener(v -> {
            if (lastWeather == null) return;
            Intent intent = new Intent(this, DetailsActivity.class);
            intent.putExtra("weather", lastWeather);
            startActivity(intent);
        });

        binding.btnMap.setOnClickListener(v -> {
            startActivity(new Intent(this, WeatherMapActivity.class));
        });
    }


    private void setupRecyclerViews() {

        metricsAdapter = new WeatherMetricAdapter(new ArrayList<>());
        binding.recyclerViewMetrics.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        binding.recyclerViewMetrics.setAdapter(metricsAdapter);

        weatherAdapter = new WeatherAdapter(weatherDayList);
        binding.recyclerViewForecast.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        binding.recyclerViewForecast.setAdapter(weatherAdapter);

        hourlyAdapter = new HourlyAdapter(hourlyList);
        binding.recyclerViewHourly.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        binding.recyclerViewHourly.setAdapter(hourlyAdapter);
    }



    private void loadWeather(String city) {

        apiService.getCurrentWeather(city, API_KEY, "metric")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override
                    public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(MainActivity.this, "Город не найден", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        lastWeather = response.body();

                        updateMain(lastWeather);
                        updateMetrics(lastWeather);

                        loadForecast(
                                lastWeather.getCoord().getLat(),
                                lastWeather.getCoord().getLon()
                        );
                    }

                    @Override
                    public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
                    }
                });
    }



    private void updateMain(WeatherResponse w) {

        binding.tvCity.setText(w.getName());
        binding.tvTemperature.setText(Math.round(w.getMain().getTemp()) + "°C");

        if (w.getWeather() != null && !w.getWeather().isEmpty()) {

            String iconUrl =
                    "https://openweathermap.org/img/wn/" +
                            w.getWeather().get(0).getIcon() +
                            "@2x.png";

            Glide.with(this)
                    .load(iconUrl)
                    .into(binding.ivWeatherIcon);
        }
    }



    private void updateMetrics(WeatherResponse w) {

        List<WeatherMetric> list = new ArrayList<>();

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Температура",
                Math.round(w.getMain().getTemp()) + "°C", R.drawable.ic_temperature));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Ощущается",
                Math.round(w.getMain().getFeelsLike()) + "°C", R.drawable.ic_feels));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Влажность",
                w.getMain().getHumidity() + "%", R.drawable.ic_humidity));

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Давление",
                w.getMain().getPressure() + " гПа", R.drawable.ic_pressure));

        double wind = w.getWind() != null ? w.getWind().getSpeed() : 0;

        list.add(new WeatherMetric(WeatherMetric.TYPE_ITEM, "Ветер",
                wind + " м/с", R.drawable.ic_wind));

        metricsAdapter.updateData(list);
    }



    private void loadForecast(double lat, double lon) {

        apiService.getForecast(lat, lon, API_KEY, "metric")
                .enqueue(new Callback<ForecastResponse>() {
                    @Override
                    public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {

                        if (!response.isSuccessful() || response.body() == null) return;

                        weatherDayList.clear();
                        hourlyList.clear();

                        List<ForecastResponse.ForecastItem> all = response.body().getList();


                        int size = Math.min(8, all.size());
                        for (int i = 0; i < size; i++) {
                            hourlyList.add(all.get(i));
                        }


                        Map<String, ForecastResponse.ForecastItem> map = new LinkedHashMap<>();

                        for (ForecastResponse.ForecastItem item : all) {
                            String dayKey = item.getDtTxt().split(" ")[0];
                            map.putIfAbsent(dayKey, item);
                        }

                        for (ForecastResponse.ForecastItem item : map.values()) {

                            weatherDayList.add(new WeatherDay(
                                    item.getDtTxt().split(" ")[0],
                                    item.getMain().getTemp(),
                                    item.getWeather().get(0).getIcon(),
                                    item.getMain().getFeelsLike(),
                                    item.getWind().getDeg()
                            ));
                        }

                        hourlyAdapter.notifyDataSetChanged();
                        weatherAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onFailure(Call<ForecastResponse> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Ошибка прогноза", Toast.LENGTH_SHORT).show();
                    }
                });
    }



    private void checkLocationPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            loadWeatherByLocation();
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE
            );
        }
    }

    private void loadWeatherByLocation() {

        locationHelper.getCurrentLocation(this,
                (lat, lon) -> loadWeatherByCoords(lat, lon));
    }

    private void loadWeatherByCoords(double lat, double lon) {

        apiService.getCurrentWeatherByCoordinates(lat, lon, API_KEY, "metric")
                .enqueue(new Callback<WeatherResponse>() {
                    @Override
                    public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {

                        if (!response.isSuccessful() || response.body() == null) return;

                        lastWeather = response.body();

                        updateMain(lastWeather);
                        updateMetrics(lastWeather);
                        loadForecast(lat, lon);
                    }

                    @Override
                    public void onFailure(Call<WeatherResponse> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Ошибка GPS", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE
                && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            loadWeatherByLocation();
        }
    }
}