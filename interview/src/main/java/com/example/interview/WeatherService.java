package com.example.interview;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.json.JSONObject;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String fetchWeather(String city) {

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        return restTemplate.getForObject(url, String.class);
    }
    
    public String fetchForecast(String city) {

        String url = "https://api.openweathermap.org/data/2.5/forecast?q="
                + city + "&appid=" + apiKey + "&units=metric";

        return restTemplate.getForObject(url, String.class);
    }
    
    
}
