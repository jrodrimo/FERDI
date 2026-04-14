package com.example.tshirtagent.domain.model;

import java.util.List;
import java.util.Set;

public record ManufacturerCatalog(
        List<Fabric> fabrics,
        List<CutTemplate> cuts,
        List<ColorOption> bodyColors,
        List<ColorOption> printColors,
        List<PrintMethod> printMethods,
        List<PlacementZone> placementZones,
        Set<String> allowedFabricBodyColorPairs,
        Set<String> allowedFabricPrintMethodPairs,
        Set<String> allowedPrintMethodPrintColorPairs
) {
    public boolean isAllowedBodyColor(String fabricCode, String bodyColorCode) {
        return allowedFabricBodyColorPairs.contains(fabricCode + ":" + bodyColorCode);
    }

    public boolean isAllowedPrintMethod(String fabricCode, String printMethodCode) {
        return allowedFabricPrintMethodPairs.contains(fabricCode + ":" + printMethodCode);
    }

    public boolean isAllowedPrintColor(String printMethodCode, String printColorCode) {
        return allowedPrintMethodPrintColorPairs.contains(printMethodCode + ":" + printColorCode);
    }
}
