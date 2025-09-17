package com.example.diplom.service;

import com.example.diplom.model.MethodsNames;
import com.example.diplom.model.TrafficDataRequest;

import java.util.List;

public interface AnalyzingMethod {
    MethodsNames getType();
    List<Double> analyze(TrafficDataRequest request);
}
