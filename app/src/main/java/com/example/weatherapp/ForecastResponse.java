package com.example.weatherapp;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ForecastResponse {

    private List<ForecastItem> list;

    public List<ForecastItem> getList() {
        return list;
    }

    public static class ForecastItem {

        private Main main;
        private List<Weather> weather;

        @SerializedName("dt_txt")
        private String dtTxt;

        private Wind wind;

        public Main getMain() {
            return main;
        }

        public List<Weather> getWeather() {
            return weather;
        }

        public String getDtTxt() {
            return dtTxt;
        }

        public Wind getWind() {
            return wind;
        }
    }

    public static class Main {

        private double temp;

        @SerializedName("feels_like")
        private double feelsLike;

        public double getTemp() {
            return temp;
        }

        public double getFeelsLike() {
            return feelsLike;
        }
    }

    public static class Wind {

        private double speed;
        private int deg;

        public double getSpeed() {
            return speed;
        }

        public int getDeg() {
            return deg;
        }
    }

    public static class Weather {

        private String icon;

        public String getIcon() {
            return icon;
        }
    }
}