package com.example.diplom.controller;

import com.example.diplom.model.ForecastResponse;
import com.example.diplom.model.TrafficDataRequest;
import com.example.diplom.service.IntensityAnalyzingService;
import jakarta.validation.Valid;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/forecast")
public class TrafficForecastController {
    private final IntensityAnalyzingService intensityAnalyzingService;

    public TrafficForecastController(IntensityAnalyzingService intensityAnalyzingService) {
        this.intensityAnalyzingService = intensityAnalyzingService;
    }

    @SneakyThrows
    @PostMapping
    public ForecastResponse forecast(@Valid @RequestBody TrafficDataRequest request) {
        return intensityAnalyzingService.forecast(request);
    }
}
