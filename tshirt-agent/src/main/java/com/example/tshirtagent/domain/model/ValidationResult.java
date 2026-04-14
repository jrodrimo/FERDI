package com.example.tshirtagent.domain.model;

import java.util.List;

public record ValidationResult(boolean valid, List<ValidationIssue> issues) {
    public static ValidationResult ok() {
        return new ValidationResult(true, List.of());
    }

    public static ValidationResult fail(List<ValidationIssue> issues) {
        return new ValidationResult(false, List.copyOf(issues));
    }
}
