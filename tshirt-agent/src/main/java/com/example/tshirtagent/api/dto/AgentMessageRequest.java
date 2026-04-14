package com.example.tshirtagent.api.dto;

import jakarta.validation.constraints.NotBlank;

public record AgentMessageRequest(@NotBlank String message) {
}
