package com.example.tshirtagent.application.service.impl;

import com.example.tshirtagent.application.service.DesignConfigurationService;
import com.example.tshirtagent.application.service.ValidationService;
import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.model.ManufacturerCatalog;
import com.example.tshirtagent.domain.model.PlacementZone;
import com.example.tshirtagent.domain.model.PrintMethod;
import com.example.tshirtagent.domain.model.ValidationIssue;
import com.example.tshirtagent.domain.model.ValidationResult;
import com.example.tshirtagent.domain.repository.CatalogRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefaultValidationService implements ValidationService {

    private final DesignConfigurationService configurationService;
    private final CatalogRepository catalogRepository;

    public DefaultValidationService(DesignConfigurationService configurationService, CatalogRepository catalogRepository) {
        this.configurationService = configurationService;
        this.catalogRepository = catalogRepository;
    }

    @Override
    public ValidationResult validate(UUID configurationId) {
        DesignConfiguration config = configurationService.getConfiguration(configurationId);
        ManufacturerCatalog catalog = catalogRepository.getActiveCatalog();
        List<ValidationIssue> issues = new ArrayList<>();

        if (config.getFabricCode() == null || config.getFabricCode().isBlank()) {
            issues.add(new ValidationIssue("FABRIC_MISSING", "Fabric must be selected."));
        }
        if (config.getCutCode() == null || config.getCutCode().isBlank()) {
            issues.add(new ValidationIssue("CUT_MISSING", "Cut must be selected."));
        }
        if (config.getBodyColorCode() == null || config.getBodyColorCode().isBlank()) {
            issues.add(new ValidationIssue("BODY_COLOR_MISSING", "Body colour must be selected."));
        }
        if (config.getPrintMethodCode() == null || config.getPrintMethodCode().isBlank()) {
            issues.add(new ValidationIssue("PRINT_METHOD_MISSING", "Print method must be selected."));
        }

        if (issues.isEmpty() && !catalog.isAllowedBodyColor(config.getFabricCode(), config.getBodyColorCode())) {
            issues.add(new ValidationIssue("BODY_COLOR_NOT_ALLOWED", "Selected body colour is not allowed for this fabric."));
        }

        if (issues.isEmpty() && !catalog.isAllowedPrintMethod(config.getFabricCode(), config.getPrintMethodCode())) {
            issues.add(new ValidationIssue("PRINT_METHOD_NOT_ALLOWED", "Selected print method is not allowed for this fabric."));
        }

        Optional<PrintMethod> printMethod = catalog.printMethods().stream()
                .filter(method -> method.code().equals(config.getPrintMethodCode()))
                .findFirst();

        if (config.getPrintColorCodes() == null || config.getPrintColorCodes().isEmpty()) {
            issues.add(new ValidationIssue("PRINT_COLORS_MISSING", "At least one print colour must be selected."));
        } else {
            if (printMethod.isPresent() && config.getPrintColorCodes().size() > printMethod.get().maxColors()) {
                issues.add(new ValidationIssue("TOO_MANY_PRINT_COLORS", "Too many print colours for the selected print method."));
            }
            for (String printColorCode : config.getPrintColorCodes()) {
                if (!catalog.isAllowedPrintColor(config.getPrintMethodCode(), printColorCode)) {
                    issues.add(new ValidationIssue("PRINT_COLOR_NOT_ALLOWED", "Print colour not allowed: " + printColorCode));
                }
            }
        }

        for (var placement : config.getPlacements()) {
            PlacementZone zone = catalog.placementZones().stream()
                    .filter(z -> z.code().equals(placement.zoneCode()))
                    .findFirst()
                    .orElse(null);
            if (zone == null) {
                issues.add(new ValidationIssue("PLACEMENT_ZONE_INVALID", "Unknown placement zone: " + placement.zoneCode()));
                continue;
            }
            if (placement.widthCm().compareTo(zone.maxWidthCm()) > 0 || placement.heightCm().compareTo(zone.maxHeightCm()) > 0) {
                issues.add(new ValidationIssue("PLACEMENT_TOO_LARGE", "Placement exceeds the maximum printable area for zone " + placement.zoneCode()));
            }
        }

        if (config.getMeasurementProfile() == null) {
            issues.add(new ValidationIssue("MEASUREMENTS_MISSING", "Measurements must be provided."));
        }

        return issues.isEmpty() ? ValidationResult.ok() : ValidationResult.fail(issues);
    }
}
