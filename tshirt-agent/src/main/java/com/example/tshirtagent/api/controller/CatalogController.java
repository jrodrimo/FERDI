package com.example.tshirtagent.api.controller;

import com.example.tshirtagent.domain.model.ManufacturerCatalog;
import com.example.tshirtagent.domain.repository.CatalogRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/catalog")
public class CatalogController {

    private final CatalogRepository catalogRepository;

    public CatalogController(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    @GetMapping
    public ManufacturerCatalog getCatalog() {
        return catalogRepository.getActiveCatalog();
    }
}
