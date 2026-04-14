package com.example.tshirtagent.api.controller;

import com.example.tshirtagent.api.dto.AgentMessageRequest;
import com.example.tshirtagent.api.dto.BasicOptionsRequest;
import com.example.tshirtagent.api.dto.MeasurementRequest;
import com.example.tshirtagent.api.dto.PlacementsRequest;
import com.example.tshirtagent.api.dto.PrintColorsRequest;
import com.example.tshirtagent.api.mapper.ApiMapper;
import com.example.tshirtagent.application.orchestration.AgentReply;
import com.example.tshirtagent.application.orchestration.AgentService;
import com.example.tshirtagent.application.service.DesignConfigurationService;
import com.example.tshirtagent.application.service.FitService;
import com.example.tshirtagent.application.service.ProductionSpecService;
import com.example.tshirtagent.application.service.ValidationService;
import com.example.tshirtagent.domain.model.DesignConfiguration;
import com.example.tshirtagent.domain.model.ValidationResult;
import com.example.tshirtagent.export.dto.ProductionSpecDto;
import com.example.tshirtagent.fit.model.FitRecommendation;
import jakarta.validation.Valid;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/configurations")
public class ConfigurationController {

    private final DesignConfigurationService configurationService;
    private final ValidationService validationService;
    private final FitService fitService;
    private final ProductionSpecService productionSpecService;
    private final AgentService agentService;
    private final ApiMapper apiMapper;

    public ConfigurationController(DesignConfigurationService configurationService,
                                   ValidationService validationService,
                                   FitService fitService,
                                   ProductionSpecService productionSpecService,
                                   AgentService agentService,
                                   ApiMapper apiMapper) {
        this.configurationService = configurationService;
        this.validationService = validationService;
        this.fitService = fitService;
        this.productionSpecService = productionSpecService;
        this.agentService = agentService;
        this.apiMapper = apiMapper;
    }

    @PostMapping
    public DesignConfiguration create() {
        return configurationService.createConfiguration();
    }

    @GetMapping("/{id}")
    public DesignConfiguration get(@PathVariable UUID id) {
        return configurationService.getConfiguration(id);
    }

    @PostMapping("/{id}/basic-options")
    public DesignConfiguration setBasicOptions(@PathVariable UUID id, @Valid @RequestBody BasicOptionsRequest request) {
        return configurationService.setBasicOptions(id, request.fabricCode(), request.cutCode(), request.bodyColorCode(), request.printMethodCode());
    }

    @PostMapping("/{id}/measurements")
    public DesignConfiguration setMeasurements(@PathVariable UUID id, @Valid @RequestBody MeasurementRequest request) {
        return configurationService.setMeasurements(id, apiMapper.toMeasurementProfile(request));
    }

    @PostMapping("/{id}/fit-recommendation")
    public FitRecommendation fitRecommendation(@PathVariable UUID id,
                                               @RequestParam(defaultValue = "REGULAR") String fitPreference,
                                               @Valid @RequestBody MeasurementRequest request) {
        return fitService.recommend(apiMapper.toMeasurementProfile(request), fitPreference);
    }

    @PostMapping("/{id}/print-colors")
    public DesignConfiguration setPrintColors(@PathVariable UUID id, @Valid @RequestBody PrintColorsRequest request) {
        return configurationService.setPrintColors(id, request.printColorCodes());
    }

    @PostMapping("/{id}/placements")
    public DesignConfiguration setPlacements(@PathVariable UUID id, @Valid @RequestBody PlacementsRequest request) {
        return configurationService.setPlacements(id, request.placements().stream().map(apiMapper::toPrintPlacement).toList());
    }

    @PostMapping("/{id}/validate")
    public ValidationResult validate(@PathVariable UUID id) {
        return validationService.validate(id);
    }

    @GetMapping("/{id}/production-spec")
    public ProductionSpecDto productionSpec(@PathVariable UUID id) {
        return productionSpecService.build(id);
    }

    @GetMapping("/{id}/production-spec.pdf")
    public ResponseEntity<byte[]> productionSpecPdf(@PathVariable UUID id) {
        byte[] pdf = productionSpecService.buildPdf(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.attachment().filename("production-spec-" + id + ".pdf").build());
        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    @PostMapping("/{id}/agent-message")
    public AgentReply agentMessage(@PathVariable UUID id, @Valid @RequestBody AgentMessageRequest request) {
        return agentService.handleMessage(id, request.message());
    }
}
