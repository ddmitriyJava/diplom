package com.example.diplom.service;

import com.example.diplom.model.MethodsNames;
import com.example.diplom.model.ForecastMetrics;
import com.example.diplom.model.ForecastResponse;
import com.example.diplom.model.TrafficDataRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class IntensityAnalyzingService {
    private final Map<MethodsNames, AnalyzingMethod> methods;
    private final ForecastAccuracyEvaluatorService forecastAccuracyEvaluatorService;

    public IntensityAnalyzingService(List<AnalyzingMethod> methods, ForecastAccuracyEvaluatorService forecastAccuracyEvaluatorService) {
        this.methods = methods.stream().collect(Collectors.toMap(AnalyzingMethod::getType, analyzingMethod -> analyzingMethod));
        this.forecastAccuracyEvaluatorService = forecastAccuracyEvaluatorService;
    }

    public ForecastResponse forecast(TrafficDataRequest request) {
        AnalyzingMethod method = methods.get(request.getMethod());
        List<Double> forecast = method.analyze(request);
        ForecastMetrics forecastMetrics = forecastAccuracyEvaluatorService.evaluate(request.getTrafficData(), forecast);
        ForecastResponse response = new ForecastResponse();
        response.setForecast(forecast);
        response.setMetrics(forecastMetrics);

        return response;
    }
}
