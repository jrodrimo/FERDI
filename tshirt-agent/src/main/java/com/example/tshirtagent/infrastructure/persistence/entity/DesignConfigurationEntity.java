package com.example.tshirtagent.infrastructure.persistence.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "design_configuration")
public class DesignConfigurationEntity {

    @Id
    private UUID id;

    private String fabricCode;
    private String cutCode;
    private String bodyColorCode;
    private String printMethodCode;

    @Embedded
    private MeasurementProfileEmbeddable measurementProfile;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "design_configuration_print_color", joinColumns = @JoinColumn(name = "configuration_id"))
    @Column(name = "print_color_code")
    private List<String> printColorCodes = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "design_configuration_placement", joinColumns = @JoinColumn(name = "configuration_id"))
    private List<PrintPlacementEmbeddable> placements = new ArrayList<>();

    private Instant createdAt;
    private Instant updatedAt;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getFabricCode() { return fabricCode; }
    public void setFabricCode(String fabricCode) { this.fabricCode = fabricCode; }
    public String getCutCode() { return cutCode; }
    public void setCutCode(String cutCode) { this.cutCode = cutCode; }
    public String getBodyColorCode() { return bodyColorCode; }
    public void setBodyColorCode(String bodyColorCode) { this.bodyColorCode = bodyColorCode; }
    public String getPrintMethodCode() { return printMethodCode; }
    public void setPrintMethodCode(String printMethodCode) { this.printMethodCode = printMethodCode; }
    public MeasurementProfileEmbeddable getMeasurementProfile() { return measurementProfile; }
    public void setMeasurementProfile(MeasurementProfileEmbeddable measurementProfile) { this.measurementProfile = measurementProfile; }
    public List<String> getPrintColorCodes() { return printColorCodes; }
    public void setPrintColorCodes(List<String> printColorCodes) { this.printColorCodes = printColorCodes; }
    public List<PrintPlacementEmbeddable> getPlacements() { return placements; }
    public void setPlacements(List<PrintPlacementEmbeddable> placements) { this.placements = placements; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    @Embeddable
    public static class MeasurementProfileEmbeddable {
        private BigDecimal chest;
        private BigDecimal shoulder;
        private BigDecimal bodyLength;
        private BigDecimal sleeveLength;

        public BigDecimal getChest() { return chest; }
        public void setChest(BigDecimal chest) { this.chest = chest; }
        public BigDecimal getShoulder() { return shoulder; }
        public void setShoulder(BigDecimal shoulder) { this.shoulder = shoulder; }
        public BigDecimal getBodyLength() { return bodyLength; }
        public void setBodyLength(BigDecimal bodyLength) { this.bodyLength = bodyLength; }
        public BigDecimal getSleeveLength() { return sleeveLength; }
        public void setSleeveLength(BigDecimal sleeveLength) { this.sleeveLength = sleeveLength; }
    }

    @Embeddable
    public static class PrintPlacementEmbeddable {
        private String zoneCode;
        private BigDecimal widthCm;
        private BigDecimal heightCm;
        private BigDecimal offsetX;
        private BigDecimal offsetY;
        private String artworkAssetId;

        public String getZoneCode() { return zoneCode; }
        public void setZoneCode(String zoneCode) { this.zoneCode = zoneCode; }
        public BigDecimal getWidthCm() { return widthCm; }
        public void setWidthCm(BigDecimal widthCm) { this.widthCm = widthCm; }
        public BigDecimal getHeightCm() { return heightCm; }
        public void setHeightCm(BigDecimal heightCm) { this.heightCm = heightCm; }
        public BigDecimal getOffsetX() { return offsetX; }
        public void setOffsetX(BigDecimal offsetX) { this.offsetX = offsetX; }
        public BigDecimal getOffsetY() { return offsetY; }
        public void setOffsetY(BigDecimal offsetY) { this.offsetY = offsetY; }
        public String getArtworkAssetId() { return artworkAssetId; }
        public void setArtworkAssetId(String artworkAssetId) { this.artworkAssetId = artworkAssetId; }
    }
}
