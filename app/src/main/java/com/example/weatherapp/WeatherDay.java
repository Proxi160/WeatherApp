package com.example.weatherapp;

public class WeatherDay {

    private String day;
    private double temperature;
    private String icon;

    private double feelsLike;
    private int windDeg;

    public WeatherDay(String day, double temperature, String icon, double feelsLike, int windDeg) {
        this.day = day;
        this.temperature = temperature;
        this.icon = icon;
        this.feelsLike = feelsLike;
        this.windDeg = windDeg;
    }

    public String getDay() {
        return day;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getIcon() {
        return icon;
    }

    public double getFeelsLike() {
        return feelsLike;
    }

    public int getWindDeg() {
        return windDeg;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setFeelsLike(double feelsLike) {
        this.feelsLike = feelsLike;
    }

    public void setWindDeg(int windDeg) {
        this.windDeg = windDeg;
    }
}