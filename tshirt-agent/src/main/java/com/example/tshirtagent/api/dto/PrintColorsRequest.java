package com.example.tshirtagent.api.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record PrintColorsRequest(@NotEmpty List<String> printColorCodes) {
}
