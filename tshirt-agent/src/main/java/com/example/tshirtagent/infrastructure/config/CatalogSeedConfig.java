package com.example.tshirtagent.infrastructure.config;

import com.example.tshirtagent.domain.model.ColorOption;
import com.example.tshirtagent.domain.model.CutTemplate;
import com.example.tshirtagent.domain.model.Fabric;
import com.example.tshirtagent.domain.model.ManufacturerCatalog;
import com.example.tshirtagent.domain.model.MeasurementRange;
import com.example.tshirtagent.domain.model.PlacementZone;
import com.example.tshirtagent.domain.model.PrintMethod;
import com.example.tshirtagent.domain.repository.CatalogRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Configuration
public class CatalogSeedConfig {

    @Bean
    public CatalogRepository catalogRepository() {
        ManufacturerCatalog catalog = new ManufacturerCatalog(
                List.of(
                        new Fabric("COTTON240", "Heavy Cotton 240", "100% cotton", 240, true)
                ),
                List.of(
                        new CutTemplate("REGULAR", "Regular Fit", Map.of(
                                "chest", new MeasurementRange(new BigDecimal("84"), new BigDecimal("130")),
                                "bodyLength", new MeasurementRange(new BigDecimal("58"), new BigDecimal("85"))
                        )),
                        new CutTemplate("OVERSIZED", "Oversized Fit", Map.of(
                                "chest", new MeasurementRange(new BigDecimal("90"), new BigDecimal("140")),
                                "bodyLength", new MeasurementRange(new BigDecimal("60"), new BigDecimal("90"))
                        ))
                ),
                List.of(
                        new ColorOption("BLACK", "Black", "#000000"),
                        new ColorOption("WHITE", "White", "#FFFFFF"),
                        new ColorOption("SAND", "Sand", "#D8C3A5"),
                        new ColorOption("NAVY", "Navy", "#1F2A44")
                ),
                List.of(
                        new ColorOption("WHITE", "White", "#FFFFFF"),
                        new ColorOption("CREAM", "Cream", "#F5F1E8"),
                        new ColorOption("RED", "Red", "#D32F2F"),
                        new ColorOption("BLUE", "Blue", "#1976D2")
                ),
                List.of(
                        new PrintMethod("SCREEN_PRINT", "Screen Print", 3, 0.4),
                        new PrintMethod("DTG", "Direct to Garment", 8, 0.2)
                ),
                List.of(
                        new PlacementZone("FRONT_CENTER", "Front Center", new BigDecimal("30"), new BigDecimal("40")),
                        new PlacementZone("BACK_CENTER", "Back Center", new BigDecimal("35"), new BigDecimal("45")),
                        new PlacementZone("LEFT_CHEST", "Left Chest", new BigDecimal("10"), new BigDecimal("10"))
                ),
                Set.of(
                        "COTTON240:BLACK",
                        "COTTON240:WHITE",
                        "COTTON240:SAND",
                        "COTTON240:NAVY"
                ),
                Set.of(
                        "COTTON240:SCREEN_PRINT",
                        "COTTON240:DTG"
                ),
                Set.of(
                        "SCREEN_PRINT:WHITE",
                        "SCREEN_PRINT:CREAM",
                        "SCREEN_PRINT:RED",
                        "DTG:WHITE",
                        "DTG:CREAM",
                        "DTG:RED",
                        "DTG:BLUE"
                )
        );

        return () -> catalog;
    }
}
