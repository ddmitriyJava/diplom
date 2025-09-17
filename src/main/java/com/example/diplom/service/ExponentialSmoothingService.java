package com.example.diplom.service;

import com.example.diplom.model.MethodsNames;
import com.example.diplom.model.TrafficDataRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExponentialSmoothingService implements AnalyzingMethod{
    @Override
    public MethodsNames getType() {
        return MethodsNames.EXPONENTIAL_SMOOTHING;
    }

    @Override
    public List<Double> analyze(TrafficDataRequest request) {
        return exponentialSmoothing(request.getTrafficData(), request.getAlpha());
    }

    private List<Double> exponentialSmoothing(List<Double> trafficData, double ALPHA) {
        List<Double> result = new ArrayList<>();
        double value = trafficData.getFirst();

        for (double data : trafficData) {
            value = ALPHA * data + (1 - ALPHA) * value;
            result.add(value);
        }

        return result;
    }
}
