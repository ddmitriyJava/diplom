package com.example.diplom.model;

import lombok.Data;
import java.util.List;

@Data
public class ForecastResponse {
    private List<Double> forecast;
    private ForecastMetrics metrics;
}
