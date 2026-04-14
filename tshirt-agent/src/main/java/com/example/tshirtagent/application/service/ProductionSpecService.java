package com.example.tshirtagent.application.service;

import com.example.tshirtagent.export.dto.ProductionSpecDto;

import java.util.UUID;

public interface ProductionSpecService {
    ProductionSpecDto build(UUID configurationId);
    byte[] buildPdf(UUID configurationId);
}
