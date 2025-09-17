package com.example.diplom.model;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class TrafficDataRequest {
    @NotEmpty(message = "Traffic data must not be empty")
    private List<Double> trafficData;
    MethodsNames method;
    @DecimalMin(value = "0", inclusive = false, message = "Period must be greater than 0")
    private int forecastPeriod;
    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Alpha must be greater than 0")
    @DecimalMax(value = "1.0", message = "Alpha must be less than or equal to 1")
    private Double alpha;
    @NotNull
    @DecimalMin(value = "0.0", inclusive = false, message = "Beta must be greater than 0")
    @DecimalMax(value = "1.0", message = "Beta must be less than or equal to 1")
    private Double beta;
}
