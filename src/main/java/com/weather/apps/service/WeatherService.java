package com.weather.apps.service;

import com.weather.apps.dto.OpenWeatherResponse;
import com.weather.apps.model.Weather;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import jakarta.annotation.PostConstruct;
import java.util.Map;

@Service
public class WeatherService {
    
    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);
    
    @Autowired
    private WebClient webClient;
    
    @Value("${weather.api.key:}")
    private String apiKey;
    
    @Value("${weather.api.units:metric}")
    private String units;
    
    @PostConstruct
    public void init() {
        if (apiKey == null || apiKey.trim().isEmpty() || apiKey.equals("YOUR_API_KEY_HERE")) {
            logger.warn("⚠️ Weather API key is NOT configured! Please set 'weather.api.key' in application.properties");
        } else {
            logger.info("✅ Weather API key is configured (length: {})", apiKey.length());
        }
    }
    
    // Map OpenWeatherMap weather main to our icon system
    private final Map<String, String> weatherIconMap = Map.of(
        "Clear", "sunny",
        "Clouds", "cloudy",
        "Rain", "rainy",
        "Drizzle", "rainy",
        "Thunderstorm", "stormy",
        "Snow", "snowy",
        "Mist", "cloudy",
        "Fog", "cloudy",
        "Haze", "cloudy"
    );
    
    public Weather getWeatherByCity(String city) {
        // Check if API key is configured
        if (apiKey == null || apiKey.trim().isEmpty() || apiKey.equals("YOUR_API_KEY_HERE")) {
            logger.error("API key is not configured. apiKey is null: {}, empty: {}", 
                    apiKey == null, apiKey != null && apiKey.trim().isEmpty());
            throw new RuntimeException("Weather API key is not configured. Please set 'weather.api.key' in application.properties and restart the application.");
        }
        
        logger.debug("API key configured (length: {})", apiKey.length());
        
        logger.info("Fetching weather for city: {}", city);
        
        try {
            OpenWeatherResponse response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/weather")
                            .queryParam("q", city)
                            .queryParam("appid", apiKey)
                            .queryParam("units", units)
                            .build())
                    .retrieve()
                    .bodyToMono(OpenWeatherResponse.class)
                    .block();
            
            if (response == null) {
                logger.error("Null response received for city: {}", city);
                throw new RuntimeException("No weather data received for city: " + city);
            }
            
            logger.info("Successfully fetched weather for city: {}", city);
            return mapToWeather(response);
        } catch (WebClientResponseException.NotFound e) {
            logger.error("City not found: {}", city, e);
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("City not found: " + city + (errorMsg != null ? " - " + errorMsg : ""));
        } catch (WebClientResponseException.Unauthorized e) {
            logger.error("Unauthorized - Invalid API key", e);
            throw new RuntimeException("Invalid API key. Please check your weather.api.key configuration. The API key may need to be activated (can take up to 10 minutes after creation).");
        } catch (WebClientResponseException.BadRequest e) {
            logger.error("Bad request for city: {}", city, e);
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("Invalid request: " + (errorMsg != null ? errorMsg : e.getMessage()));
        } catch (WebClientResponseException e) {
            logger.error("WebClient error for city: {}", city, e);
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("Error fetching weather data: " + (errorMsg != null ? errorMsg : e.getMessage()));
        } catch (Exception e) {
            logger.error("Unexpected error fetching weather for city: {}", city, e);
            throw new RuntimeException("Failed to fetch weather data: " + e.getMessage());
        }
    }
    
    public Weather getWeatherByCityAndCountry(String city, String country) {
        if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_API_KEY_HERE")) {
            throw new RuntimeException("Weather API key is not configured. Please set 'weather.api.key' in application.properties");
        }
        
        try {
            String query = city + "," + country;
            OpenWeatherResponse response = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/weather")
                            .queryParam("q", query)
                            .queryParam("appid", apiKey)
                            .queryParam("units", units)
                            .build())
                    .retrieve()
                    .bodyToMono(OpenWeatherResponse.class)
                    .block();
            
            if (response == null) {
                throw new RuntimeException("No weather data received for city: " + city + ", country: " + country);
            }
            
            return mapToWeather(response);
        } catch (WebClientResponseException.NotFound e) {
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("City not found: " + city + ", " + country + (errorMsg != null ? " - " + errorMsg : ""));
        } catch (WebClientResponseException.Unauthorized e) {
            throw new RuntimeException("Invalid API key. Please check your weather.api.key configuration. The API key may need to be activated (can take up to 10 minutes after creation).");
        } catch (WebClientResponseException.BadRequest e) {
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("Invalid request: " + (errorMsg != null ? errorMsg : e.getMessage()));
        } catch (WebClientResponseException e) {
            String errorMsg = extractErrorMessage(e);
            throw new RuntimeException("Error fetching weather data: " + (errorMsg != null ? errorMsg : e.getMessage()));
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch weather data: " + e.getMessage());
        }
    }
    
    private String extractErrorMessage(WebClientResponseException e) {
        try {
            String responseBody = e.getResponseBodyAsString();
            if (responseBody != null && responseBody.contains("message")) {
                // Try to extract message from JSON response
                int messageIndex = responseBody.indexOf("\"message\"");
                if (messageIndex != -1) {
                    int start = responseBody.indexOf("\"", messageIndex + 10) + 1;
                    int end = responseBody.indexOf("\"", start);
                    if (end > start) {
                        return responseBody.substring(start, end);
                    }
                }
            }
        } catch (Exception ex) {
            // Ignore parsing errors
        }
        return null;
    }
    
    public Map<String, String> getConfigInfo() {
        Map<String, String> info = new java.util.HashMap<>();
        if (apiKey == null) {
            info.put("apiKey", "null");
            info.put("apiKeyLength", "0");
            info.put("status", "NOT_CONFIGURED");
        } else if (apiKey.trim().isEmpty()) {
            info.put("apiKey", "empty");
            info.put("apiKeyLength", "0");
            info.put("status", "NOT_CONFIGURED");
        } else if (apiKey.equals("YOUR_API_KEY_HERE")) {
            info.put("apiKey", "placeholder");
            info.put("apiKeyLength", String.valueOf(apiKey.length()));
            info.put("status", "NOT_CONFIGURED");
        } else {
            info.put("apiKey", "configured");
            info.put("apiKeyLength", String.valueOf(apiKey.length()));
            info.put("apiKeyPreview", apiKey.substring(0, Math.min(8, apiKey.length())) + "...");
            info.put("status", "CONFIGURED");
        }
        info.put("units", units);
        return info;
    }
    
    private Weather mapToWeather(OpenWeatherResponse response) {
        Weather weather = new Weather();
        weather.setCity(response.getName());
        weather.setCountry(response.getSys() != null ? response.getSys().getCountry() : "N/A");
        weather.setTemperature(response.getMain() != null && response.getMain().getTemp() != null 
                ? response.getMain().getTemp() : 0.0);
        weather.setHumidity(response.getMain() != null && response.getMain().getHumidity() != null 
                ? response.getMain().getHumidity() : 0.0);
        weather.setWindSpeed(response.getWind() != null && response.getWind().getSpeed() != null 
                ? response.getWind().getSpeed() * 3.6 : 0.0); // Convert m/s to km/h
        
        if (response.getWeather() != null && !response.getWeather().isEmpty()) {
            OpenWeatherResponse.Weather weatherData = response.getWeather().get(0);
            weather.setDescription(weatherData.getDescription());
            // Map OpenWeatherMap main weather to our icon system
            String mainWeather = weatherData.getMain();
            weather.setIcon(weatherIconMap.getOrDefault(mainWeather, "cloudy"));
        } else {
            weather.setDescription("N/A");
            weather.setIcon("cloudy");
        }
        
        return weather;
    }
}

