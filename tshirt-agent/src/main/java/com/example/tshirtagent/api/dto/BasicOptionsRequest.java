package com.example.tshirtagent.api.dto;

import jakarta.validation.constraints.NotBlank;

public record BasicOptionsRequest(
        @NotBlank String fabricCode,
        @NotBlank String cutCode,
        @NotBlank String bodyColorCode,
        @NotBlank String printMethodCode
) {
}
