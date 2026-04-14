package com.example.tshirtagent.application.service.impl;

import com.example.tshirtagent.application.service.DesignConfigurationService;
import com.example.tshirtagent.application.service.ProductionSpecService;
import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.export.dto.ProductionSpecDto;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

@Service
public class DefaultProductionSpecService implements ProductionSpecService {

    private final DesignConfigurationService configurationService;

    public DefaultProductionSpecService(DesignConfigurationService configurationService) {
        this.configurationService = configurationService;
    }

    @Override
    public ProductionSpecDto build(UUID configurationId) {
        DesignConfiguration config = configurationService.getConfiguration(configurationId);
        return new ProductionSpecDto(
                config.getId(),
                config.getFabricCode(),
                config.getCutCode(),
                config.getBodyColorCode(),
                config.getPrintMethodCode(),
                config.getPrintColorCodes(),
                config.getPlacements().stream().map(p -> p.zoneCode()).toList(),
                Instant.now()
        );
    }

    @Override
    public byte[] buildPdf(UUID configurationId) {
        ProductionSpecDto spec = build(configurationId);
        try (PDDocument document = new PDDocument(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
                float y = 780;
                content.beginText();
                content.setFont(font, 12);
                content.setLeading(16f);
                content.newLineAtOffset(50, y);
                content.showText("T-Shirt Production Specification");
                content.newLine();
                content.showText("Configuration ID: " + spec.configurationId());
                content.newLine();
                content.showText("Fabric: " + spec.fabricCode());
                content.newLine();
                content.showText("Cut: " + spec.cutCode());
                content.newLine();
                content.showText("Body colour: " + spec.bodyColorCode());
                content.newLine();
                content.showText("Print method: " + spec.printMethodCode());
                content.newLine();
                content.showText("Print colours: " + String.join(", ", spec.printColorCodes()));
                content.newLine();
                content.showText("Placement zones: " + String.join(", ", spec.placementZones()));
                content.endText();
            }

            document.save(outputStream);
            return outputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to generate PDF", e);
        }
    }
}
