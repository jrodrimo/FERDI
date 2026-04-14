package com.example.tshirtagent.fit.model;

import java.util.List;
import java.util.Map;

public record FitRecommendation(
        String recommendedSize,
        String recommendedCut,
        Map<String, String> adjustedMeasurements,
        List<String> warnings
) {
}
