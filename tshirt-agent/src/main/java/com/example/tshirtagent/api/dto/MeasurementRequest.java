package com.example.tshirtagent.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MeasurementRequest(
        @NotNull @DecimalMin("1.0") BigDecimal chest,
        @NotNull @DecimalMin("1.0") BigDecimal shoulder,
        @NotNull @DecimalMin("1.0") BigDecimal bodyLength,
        @NotNull @DecimalMin("1.0") BigDecimal sleeveLength
) {
}
