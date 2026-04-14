package com.example.tshirtagent.export.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProductionSpecDto(
        UUID configurationId,
        String fabricCode,
        String cutCode,
        String bodyColorCode,
        String printMethodCode,
        List<String> printColorCodes,
        List<String> placementZones,
        Instant generatedAt
) {
}
