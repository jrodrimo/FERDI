package com.example.tshirtagent.infrastructure.persistence.mapper;

import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.domain.model.PrintPlacement;
import com.example.tshirtagent.infrastructure.persistence.entity.DesignConfigurationEntity;
import org.springframework.stereotype.Component;

@Component
public class DesignConfigurationPersistenceMapper {

    public DesignConfigurationEntity toEntity(DesignConfiguration domain) {
        DesignConfigurationEntity entity = new DesignConfigurationEntity();
        entity.setId(domain.getId());
        entity.setFabricCode(domain.getFabricCode());
        entity.setCutCode(domain.getCutCode());
        entity.setBodyColorCode(domain.getBodyColorCode());
        entity.setPrintMethodCode(domain.getPrintMethodCode());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        entity.setPrintColorCodes(domain.getPrintColorCodes());
        entity.setPlacements(domain.getPlacements().stream().map(this::toEmbeddable).toList());
        if (domain.getMeasurementProfile() != null) {
            entity.setMeasurementProfile(toEmbeddable(domain.getMeasurementProfile()));
        }
        return entity;
    }

    public DesignConfiguration toDomain(DesignConfigurationEntity entity) {
        DesignConfiguration configuration = new DesignConfiguration(entity.getId());
        configuration.setFabricCode(entity.getFabricCode());
        configuration.setCutCode(entity.getCutCode());
        configuration.setBodyColorCode(entity.getBodyColorCode());
        configuration.setPrintMethodCode(entity.getPrintMethodCode());
        configuration.setPrintColorCodes(entity.getPrintColorCodes());
        configuration.setPlacements(entity.getPlacements().stream().map(this::toDomain).toList());
        if (entity.getMeasurementProfile() != null) {
            configuration.setMeasurementProfile(toDomain(entity.getMeasurementProfile()));
        }
        return configuration;
    }

    private DesignConfigurationEntity.MeasurementProfileEmbeddable toEmbeddable(MeasurementProfile profile) {
        var embeddable = new DesignConfigurationEntity.MeasurementProfileEmbeddable();
        embeddable.setChest(profile.chest());
        embeddable.setShoulder(profile.shoulder());
        embeddable.setBodyLength(profile.bodyLength());
        embeddable.setSleeveLength(profile.sleeveLength());
        return embeddable;
    }

    private MeasurementProfile toDomain(DesignConfigurationEntity.MeasurementProfileEmbeddable embeddable) {
        return new MeasurementProfile(
                embeddable.getChest(),
                embeddable.getShoulder(),
                embeddable.getBodyLength(),
                embeddable.getSleeveLength()
        );
    }

    private DesignConfigurationEntity.PrintPlacementEmbeddable toEmbeddable(PrintPlacement placement) {
        var embeddable = new DesignConfigurationEntity.PrintPlacementEmbeddable();
        embeddable.setZoneCode(placement.zoneCode());
        embeddable.setWidthCm(placement.widthCm());
        embeddable.setHeightCm(placement.heightCm());
        embeddable.setOffsetX(placement.offsetX());
        embeddable.setOffsetY(placement.offsetY());
        embeddable.setArtworkAssetId(placement.artworkAssetId());
        return embeddable;
    }

    private PrintPlacement toDomain(DesignConfigurationEntity.PrintPlacementEmbeddable embeddable) {
        return new PrintPlacement(
                embeddable.getZoneCode(),
                embeddable.getWidthCm(),
                embeddable.getHeightCm(),
                embeddable.getOffsetX(),
                embeddable.getOffsetY(),
                embeddable.getArtworkAssetId()
        );
    }
}
