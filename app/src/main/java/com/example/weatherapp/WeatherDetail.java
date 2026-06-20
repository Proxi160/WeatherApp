package com.example.weatherapp;

public class WeatherDetail {

    private String title;
    private String value;
    private int icon;

    public WeatherDetail(String title, String value, int icon) {
        this.title = title;
        this.value = value;
        this.icon = icon;
    }

    public String getTitle() {
        return title;
    }

    public String getValue() {
        return value;
    }

    public int getIcon() {
        return icon;
    }
}