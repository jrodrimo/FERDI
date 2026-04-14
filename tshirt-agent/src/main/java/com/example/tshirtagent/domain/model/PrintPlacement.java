package com.example.tshirtagent.domain.model;

import java.math.BigDecimal;

public record PrintPlacement(
        String zoneCode,
        BigDecimal widthCm,
        BigDecimal heightCm,
        BigDecimal offsetX,
        BigDecimal offsetY,
        String artworkAssetId
) {
}
