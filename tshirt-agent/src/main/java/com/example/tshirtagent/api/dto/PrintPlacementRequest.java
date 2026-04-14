package com.example.tshirtagent.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PrintPlacementRequest(
        @NotBlank String zoneCode,
        @NotNull @DecimalMin("0.1") BigDecimal widthCm,
        @NotNull @DecimalMin("0.1") BigDecimal heightCm,
        @NotNull BigDecimal offsetX,
        @NotNull BigDecimal offsetY,
        @NotBlank String artworkAssetId
) {
}
