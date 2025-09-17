package com.example.diplom.service;

import com.example.diplom.model.MethodsNames;
import com.example.diplom.model.TrafficDataRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovingAverageService implements AnalyzingMethod{
    @Override
    public List<Double> analyze(TrafficDataRequest request) {
        return movingAverage(request.getTrafficData(), request.getForecastPeriod());
    }

    @Override
    public MethodsNames getType(){
        return MethodsNames.MOVING_AVERAGE;
    }

    private List<Double> movingAverage(List<Double> trafficData, int period) {
        List<Double> result = new ArrayList<>();

        for (int i = 0; i < trafficData.size() - period + 1; i++) {
            double sum = 0;
            for (int j = i; j < period + i; j++) {
                sum += trafficData.get(j);
            }
            result.add(sum / period);
        }

        return result;
    }
}
