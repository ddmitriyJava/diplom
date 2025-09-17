package com.example.diplom.service;

import com.example.diplom.model.MethodsNames;
import com.example.diplom.model.TrafficDataRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HoltMethodService implements AnalyzingMethod{
    @Override
    public MethodsNames getType() {
        return MethodsNames.HOLT_METHOD;
    }

    @Override
    public List<Double> analyze(TrafficDataRequest request) {
        return holtMethod(request.getTrafficData(), request.getForecastPeriod(), request.getAlpha(), request.getBeta());
    }

    private List<Double> holtMethod(List<Double> trafficData, int period, double ALPHA, double BETA) {
        List<Double> result = new ArrayList<>();
        double L = trafficData.getFirst();

        double sum = 0;
        for (int i = 1; i < period; i++) {
            sum += trafficData.get(i) - trafficData.get(i - 1);
        }
        double T = sum / (period - 1);

        for (Double data : trafficData) {
            double L_new = ALPHA * data + (1 - ALPHA) * (L + T);
            double T_new = BETA * (L_new - L) + (1 - BETA) * T;
            L = L_new;
            T = T_new;
            result.add(L);
        }

        for (int i = 0; i < period; i++) {
            result.add(L + (i + 1) * T);
        }

        return result;
    }
}
