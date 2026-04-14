package com.example.tshirtagent.domain.repository;

import com.example.tshirtagent.domain.model.DesignConfiguration;

import java.util.Optional;
import java.util.UUID;

public interface DesignConfigurationRepository {
    DesignConfiguration save(DesignConfiguration configuration);
    Optional<DesignConfiguration> findById(UUID id);
}
