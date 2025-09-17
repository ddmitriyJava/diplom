package com.example.diplom.service;

import com.example.diplom.model.ForecastMetrics;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class ForecastAccuracyEvaluatorService {
    private double evaluateMAE(List<Double> actual, List<Double> forecast){
        double mae = 0;
        for (int i = 0; i < actual.size(); i++) {
            double error = Math.abs(actual.get(i) - forecast.get(i));
            mae += error;
        }
        return mae / actual.size();
    }

    private double evaluateRMSE(List<Double> actual, List<Double> forecast){
        double rmse = 0;
        for (int i = 0; i < actual.size(); i++) {
            double error = Math.abs(actual.get(i) - forecast.get(i));
            rmse += Math.pow(error, 2);
        }

        return Math.sqrt(rmse / actual.size());
    }

    private double evaluateMAPE(List<Double> actual, List<Double> forecast){
        double mape = 0;
        for (int i = 0; i < actual.size(); i++){
            double error = Math.abs(actual.get(i) - forecast.get(i));
            mape += error / actual.get(i);
        }

        return mape / actual.size() * 100;
    }

    public ForecastMetrics evaluate(List<Double> actual, List<Double> forecast){
        if(actual.size() > forecast.size()) {
            actual = actual.subList(actual.size() - forecast.size(), actual.size());
        } else {
            forecast = forecast.subList(0, actual.size());
        }

        ForecastMetrics forecastMetrics = new ForecastMetrics();
        forecastMetrics.setMae(evaluateMAE(actual, forecast));
        forecastMetrics.setRmse(evaluateRMSE(actual, forecast));
        forecastMetrics.setMape(evaluateMAPE(actual, forecast));

        return forecastMetrics;
    }
}
