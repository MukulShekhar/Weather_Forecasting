package com.weather.apps.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Weather {
    private String city;
    private String country;
    private double temperature;
    private String description;
    private double humidity;
    private double windSpeed;
    private String icon;
}



