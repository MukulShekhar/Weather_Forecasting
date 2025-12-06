package com.weather.apps.controller;

import com.weather.apps.model.Weather;
import com.weather.apps.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*")
public class WeatherController {
    
    @Autowired
    private WeatherService weatherService;
    
    @GetMapping("/{city}")
    public ResponseEntity<?> getWeatherByCity(@PathVariable String city) {
        try {
            Weather weather = weatherService.getWeatherByCity(city);
            return ResponseEntity.ok(weather);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            HttpStatus status = e.getMessage().contains("not found") 
                    ? HttpStatus.NOT_FOUND 
                    : HttpStatus.INTERNAL_SERVER_ERROR;
            return ResponseEntity.status(status).body(error);
        }
    }
    
    @GetMapping("/{city}/{country}")
    public ResponseEntity<?> getWeatherByCityAndCountry(
            @PathVariable String city,
            @PathVariable String country) {
        try {
            Weather weather = weatherService.getWeatherByCityAndCountry(city, country);
            return ResponseEntity.ok(weather);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            HttpStatus status = e.getMessage().contains("not found") 
                    ? HttpStatus.NOT_FOUND 
                    : HttpStatus.INTERNAL_SERVER_ERROR;
            return ResponseEntity.status(status).body(error);
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Weather API is running!");
    }
    
    @GetMapping("/test/{city}")
    public ResponseEntity<?> testWeather(@PathVariable String city) {
        try {
            Weather weather = weatherService.getWeatherByCity(city);
            return ResponseEntity.ok(weather);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            error.put("type", e.getClass().getSimpleName());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
    
    @GetMapping("/config/check")
    public ResponseEntity<Map<String, String>> checkConfig() {
        Map<String, String> config = new HashMap<>();
        try {
            weatherService.getWeatherByCity("London");
            config.put("status", "ok");
            config.put("message", "API key is configured and working");
        } catch (RuntimeException e) {
            config.put("status", "error");
            config.put("message", e.getMessage());
        }
        return ResponseEntity.ok(config);
    }
    
    @GetMapping("/config/info")
    public ResponseEntity<Map<String, String>> getConfigInfo() {
        return ResponseEntity.ok(weatherService.getConfigInfo());
    }
}

