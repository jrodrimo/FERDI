package com.example.tshirtagent.domain.repository;

import com.example.tshirtagent.domain.model.ManufacturerCatalog;

public interface CatalogRepository {
    ManufacturerCatalog getActiveCatalog();
}
