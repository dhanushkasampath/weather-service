package com.learn.weather_service.service;

import com.learn.weather_service.entity.Weather;
import com.learn.weather_service.repository.WeatherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class WeatherService {
    private final WeatherRepository weatherRepository;

    public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    public String getWeatherByCity(String city) {
        System.out.println("Fetching Data from DB for city: " + city);
        Optional<Weather> weather = weatherRepository.findByCity(city);
        return weather.map(Weather::getForecast).orElse("Weather data not available");
    }

    public String updateWeather(String city, String weatherUpdate) {
        weatherRepository.findByCity(city).ifPresent(weather -> {
            weather.setForecast(weatherUpdate);
            weatherRepository.save(weather);
        });
        return weatherUpdate;
    }

    @Transactional
    public void deleteWeather(String city) {
        System.out.println("Removing weather data for city: " + city);
        weatherRepository.deleteByCity(city);
    }
}
