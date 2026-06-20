package com.example.weatherapp;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class WeatherResponse implements java.io.Serializable {


    private Main main;
    private Wind wind;
    private List<Weather> weather;
    private int visibility;
    private Clouds clouds;

    public Clouds getClouds() {
        return clouds;
    }
    private long dt;

    public long getDt() {
        return dt;
    }
    private int timezone;

    public int getTimezone() {
        return timezone;
    }
    private Sys sys;


    public Sys getSys() {
        return sys;
    }

    public int getVisibility() {
        return visibility;
    }
    private String name;
    private Coord coord;

    public Main getMain() {
        return main;
    }

    public Wind getWind() {
        return wind;
    }

    public List<Weather> getWeather() {
        return weather;
    }

    public String getName() {
        return name;
    }

    public Coord getCoord() {
        return coord;
    }
    private static final long serialVersionUID = 1L;
    public static class Coord implements java.io.Serializable {

        private double lat;
        private double lon;

        public double getLat() {
            return lat;
        }

        public double getLon() {
            return lon;
        }
    }

    public static class Main implements java.io.Serializable {

        private double temp;

        @SerializedName("feels_like")
        private double feelsLike;

        @SerializedName("temp_min")
        private double tempMin;

        @SerializedName("temp_max")
        private double tempMax;

        private int humidity;
        private int pressure;

        public double getTemp() {
            return temp;
        }

        public double getFeelsLike() {
            return feelsLike;
        }

        public double getTempMin() {
            return tempMin;
        }

        public double getTempMax() {
            return tempMax;
        }

        public int getHumidity() {
            return humidity;
        }

        public int getPressure() {
            return pressure;
        }
    }


    public static class Wind implements java.io.Serializable {

        private double speed;
        private int deg;

        @SerializedName("gust")
        private double gust;

        public double getSpeed() {
            return speed;
        }

        public int getDeg() {
            return deg;
        }

        public double getGust() {
            return gust;
        }
    }
    public static class Clouds implements java.io.Serializable {

        private int all;

        public int getAll() {
            return all;
        }
    }

    public static class Weather implements java.io.Serializable {

        private String description;
        private String icon;

        public String getDescription() {
            return description;
        }

        public String getIcon() {
            return icon;
        }
    }
    public static class Sys implements java.io.Serializable {

        private long sunrise;
        private long sunset;

        public long getSunrise() {
            return sunrise;
        }

        public long getSunset() {
            return sunset;
        }
    }
}