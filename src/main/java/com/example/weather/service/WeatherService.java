package com.example.weather.service;

import com.example.weather.dto.WeatherDto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    // 1. application.properties에 설정한 API 키를 가져옴
    @Value("${weather.api.key}")
    private String apiKey;

    private final String BASE_URL = "http://api.openweathermap.org/data/2.5/weather";

    public WeatherDto getWeatherData(String city) {

        // 2. 외부와 통신할 때 사용하는 스프링의 도구
        RestTemplate restTemplate = new RestTemplate();

        // 3. 요청 주소 조립 (도시이름, API키, 섭씨온도, 한국어 설정)
        String url = String.format("%s?q=%s&appid=%s&units=metric&lang=kr",
                BASE_URL, city, apiKey);

        // 4. 실제로 API를 호출해서 결과를 WeatherDto 그릇에 담아옴
        return restTemplate.getForObject(url, WeatherDto.class);
    }
}
