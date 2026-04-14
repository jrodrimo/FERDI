package com.example.tshirtagent.application.service.impl;

import com.example.tshirtagent.application.service.DesignConfigurationService;
import com.example.tshirtagent.common.exception.NotFoundException;
import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.domain.model.PrintPlacement;
import com.example.tshirtagent.domain.repository.DesignConfigurationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultDesignConfigurationService implements DesignConfigurationService {

    private final DesignConfigurationRepository configurationRepository;

    public DefaultDesignConfigurationService(DesignConfigurationRepository configurationRepository) {
        this.configurationRepository = configurationRepository;
    }

    @Override
    public DesignConfiguration createConfiguration() {
        DesignConfiguration configuration = new DesignConfiguration(UUID.randomUUID());
        return configurationRepository.save(configuration);
    }

    @Override
    public DesignConfiguration setBasicOptions(UUID configurationId, String fabricCode, String cutCode, String bodyColorCode, String printMethodCode) {
        DesignConfiguration configuration = getConfiguration(configurationId);
        configuration.setFabricCode(fabricCode);
        configuration.setCutCode(cutCode);
        configuration.setBodyColorCode(bodyColorCode);
        configuration.setPrintMethodCode(printMethodCode);
        return configurationRepository.save(configuration);
    }

    @Override
    public DesignConfiguration setMeasurements(UUID configurationId, MeasurementProfile profile) {
        DesignConfiguration configuration = getConfiguration(configurationId);
        configuration.setMeasurementProfile(profile);
        return configurationRepository.save(configuration);
    }

    @Override
    public DesignConfiguration setPrintColors(UUID configurationId, List<String> printColorCodes) {
        DesignConfiguration configuration = getConfiguration(configurationId);
        configuration.setPrintColorCodes(printColorCodes);
        return configurationRepository.save(configuration);
    }

    @Override
    public DesignConfiguration setPlacements(UUID configurationId, List<PrintPlacement> placements) {
        DesignConfiguration configuration = getConfiguration(configurationId);
        configuration.setPlacements(placements);
        return configurationRepository.save(configuration);
    }

    @Override
    public DesignConfiguration getConfiguration(UUID configurationId) {
        return configurationRepository.findById(configurationId)
                .orElseThrow(() -> new NotFoundException("Configuration not found: " + configurationId));
    }
}
