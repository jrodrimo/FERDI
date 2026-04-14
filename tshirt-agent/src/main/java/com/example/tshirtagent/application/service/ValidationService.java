package com.example.tshirtagent.application.service;

import com.example.tshirtagent.domain.model.ValidationResult;

import java.util.UUID;

public interface ValidationService {
    ValidationResult validate(UUID configurationId);
}
