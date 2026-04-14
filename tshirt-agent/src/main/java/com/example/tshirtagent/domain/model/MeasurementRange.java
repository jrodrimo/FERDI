package com.example.tshirtagent.domain.model;

import java.math.BigDecimal;

public record MeasurementRange(BigDecimal min, BigDecimal max) {
    public boolean contains(BigDecimal value) {
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }
}
