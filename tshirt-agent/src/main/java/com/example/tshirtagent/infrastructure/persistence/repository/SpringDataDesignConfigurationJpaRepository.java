package com.example.tshirtagent.infrastructure.persistence.repository;

import com.example.tshirtagent.infrastructure.persistence.entity.DesignConfigurationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataDesignConfigurationJpaRepository extends JpaRepository<DesignConfigurationEntity, UUID> {
}
