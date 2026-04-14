package com.example.tshirtagent.application.service;

import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.domain.model.PrintPlacement;

import java.util.List;
import java.util.UUID;

public interface DesignConfigurationService {
    DesignConfiguration createConfiguration();
    DesignConfiguration setBasicOptions(UUID configurationId, String fabricCode, String cutCode, String bodyColorCode, String printMethodCode);
    DesignConfiguration setMeasurements(UUID configurationId, MeasurementProfile profile);
    DesignConfiguration setPrintColors(UUID configurationId, List<String> printColorCodes);
    DesignConfiguration setPlacements(UUID configurationId, List<PrintPlacement> placements);
    DesignConfiguration getConfiguration(UUID configurationId);
}
