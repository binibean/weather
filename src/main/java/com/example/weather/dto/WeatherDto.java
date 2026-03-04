package com.example.weather.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WeatherDto {

    private String name;
    private Main main;
    private List<Weather> weather;
    private Wind wind;

    @Getter
    @Setter
    public static class Main{
        private double temp;
        private double feels_like; // 체감 온도
        private int humidity; // 습도

    }

    @Getter
    @Setter
    public static class Weather{
        private String description; // 날씨 설명(흐림, 맑음)
        private String icon;
    }

    @Getter
    @Setter
    public static class Wind{
        private double speed; // 풍속
    }
}
