package com.example.tshirtagent.infrastructure.persistence.adapter;

import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.repository.DesignConfigurationRepository;
import com.example.tshirtagent.infrastructure.persistence.mapper.DesignConfigurationPersistenceMapper;
import com.example.tshirtagent.infrastructure.persistence.repository.SpringDataDesignConfigurationJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaDesignConfigurationRepositoryAdapter implements DesignConfigurationRepository {

    private final SpringDataDesignConfigurationJpaRepository jpaRepository;
    private final DesignConfigurationPersistenceMapper mapper;

    public JpaDesignConfigurationRepositoryAdapter(SpringDataDesignConfigurationJpaRepository jpaRepository,
                                                   DesignConfigurationPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public DesignConfiguration save(DesignConfiguration configuration) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(configuration)));
    }

    @Override
    public Optional<DesignConfiguration> findById(UUID id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }
}
