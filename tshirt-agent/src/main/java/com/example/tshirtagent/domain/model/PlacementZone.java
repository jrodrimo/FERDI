package com.example.tshirtagent.domain.model;

import java.math.BigDecimal;

public record PlacementZone(String code, String name, BigDecimal maxWidthCm, BigDecimal maxHeightCm) {
}
