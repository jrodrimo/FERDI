package com.example.tshirtagent.domain.model;

import java.math.BigDecimal;

public record MeasurementProfile(BigDecimal chest, BigDecimal shoulder, BigDecimal bodyLength, BigDecimal sleeveLength) {
}
