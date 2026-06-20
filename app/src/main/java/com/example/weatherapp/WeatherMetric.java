package com.example.weatherapp;

public class WeatherMetric {

    public static final int TYPE_HEADER = 0;
    public static final int TYPE_ITEM = 1;

    private int type;
    private String title;
    private String value;
    private int icon;

    public WeatherMetric(int type, String title, String value, int icon) {
        this.type = type;
        this.title = title;
        this.value = value;
        this.icon = icon;
    }

    public int getType() {
        return type;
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