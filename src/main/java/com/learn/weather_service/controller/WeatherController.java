package com.learn.weather_service.controller;

import com.learn.weather_service.entity.Weather;
import com.learn.weather_service.repository.WeatherRepository;
import com.learn.weather_service.service.WeatherService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;
    private final WeatherRepository weatherRepository;

    public WeatherController(WeatherService weatherService, WeatherRepository weatherRepository) {
        this.weatherService = weatherService;
        this.weatherRepository = weatherRepository;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('WEATHER_READ')")//now both admin and user able to access this endpoint
//    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")//this also possible
    public String getWeather(@RequestParam String city){
        return weatherService.getWeatherByCity(city);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('WEATHER_WRITE')")
    public Weather addWeather(@RequestBody Weather weather){
        return weatherRepository.save(weather);
    }

    @GetMapping("/all")
    public List<Weather> getAllWeather(){
        return weatherRepository.findAll();
    }

    @PutMapping("/{city}")
    public String updateWeather(@PathVariable String city, @RequestParam String weatherUpdate){
        return weatherService.updateWeather(city, weatherUpdate);
    }

    @DeleteMapping("/{city}")
    @PreAuthorize("hasAuthority('WEATHER_DELETE')")
    public String deleteWeather(@PathVariable String city){
        weatherService.deleteWeather(city);
        return "Weather data for " + city + "has been deleted";
    }

    @GetMapping("/health")
    public String getHealth(){
        return "Healthy";
    }

}
