package com.example.tshirtagent.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DesignConfiguration {
    private final UUID id;
    private String fabricCode;
    private String cutCode;
    private String bodyColorCode;
    private String printMethodCode;
    private MeasurementProfile measurementProfile;
    private List<String> printColorCodes = new ArrayList<>();
    private List<PrintPlacement> placements = new ArrayList<>();
    private Instant createdAt;
    private Instant updatedAt;

    public DesignConfiguration(UUID id) {
        this.id = id;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public String getFabricCode() { return fabricCode; }
    public String getCutCode() { return cutCode; }
    public String getBodyColorCode() { return bodyColorCode; }
    public String getPrintMethodCode() { return printMethodCode; }
    public MeasurementProfile getMeasurementProfile() { return measurementProfile; }
    public List<String> getPrintColorCodes() { return printColorCodes; }
    public List<PrintPlacement> getPlacements() { return placements; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    public void setFabricCode(String fabricCode) { this.fabricCode = fabricCode; touch(); }
    public void setCutCode(String cutCode) { this.cutCode = cutCode; touch(); }
    public void setBodyColorCode(String bodyColorCode) { this.bodyColorCode = bodyColorCode; touch(); }
    public void setPrintMethodCode(String printMethodCode) { this.printMethodCode = printMethodCode; touch(); }
    public void setMeasurementProfile(MeasurementProfile measurementProfile) { this.measurementProfile = measurementProfile; touch(); }
    public void setPrintColorCodes(List<String> printColorCodes) { this.printColorCodes = new ArrayList<>(printColorCodes); touch(); }
    public void setPlacements(List<PrintPlacement> placements) { this.placements = new ArrayList<>(placements); touch(); }

    private void touch() { this.updatedAt = Instant.now(); }
}
