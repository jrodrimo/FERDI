package com.example.tshirtagent.domain.model;

import java.util.Map;

public record CutTemplate(String code, String name, Map<String, MeasurementRange> editableMeasurements) {
}
