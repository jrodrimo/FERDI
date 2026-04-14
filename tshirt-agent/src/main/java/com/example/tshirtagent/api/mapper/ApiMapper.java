package com.example.tshirtagent.api.mapper;

import com.example.tshirtagent.api.dto.MeasurementRequest;
import com.example.tshirtagent.api.dto.PrintPlacementRequest;
import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.domain.model.PrintPlacement;
import org.springframework.stereotype.Component;

@Component
public class ApiMapper {

    public MeasurementProfile toMeasurementProfile(MeasurementRequest request) {
        return new MeasurementProfile(
                request.chest(),
                request.shoulder(),
                request.bodyLength(),
                request.sleeveLength()
        );
    }

    public PrintPlacement toPrintPlacement(PrintPlacementRequest request) {
        return new PrintPlacement(
                request.zoneCode(),
                request.widthCm(),
                request.heightCm(),
                request.offsetX(),
                request.offsetY(),
                request.artworkAssetId()
        );
    }
}
