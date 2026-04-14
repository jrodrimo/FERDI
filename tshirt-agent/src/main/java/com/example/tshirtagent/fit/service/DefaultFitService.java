package com.example.tshirtagent.fit.service;

import com.example.tshirtagent.application.service.FitService;
import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.fit.model.FitRecommendation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DefaultFitService implements FitService {

    @Override
    public FitRecommendation recommend(MeasurementProfile profile, String fitPreference) {
        String size;
        double chest = profile.chest().doubleValue();
        if (chest < 92) {
            size = "S";
        } else if (chest < 100) {
            size = "M";
        } else if (chest < 108) {
            size = "L";
        } else {
            size = "XL";
        }

        String cut = (fitPreference == null || fitPreference.isBlank()) ? "REGULAR" : fitPreference.toUpperCase();
        Map<String, String> adjusted = new HashMap<>();
        adjusted.put("bodyLength", profile.bodyLength().toPlainString());
        adjusted.put("sleeveLength", profile.sleeveLength().toPlainString());

        List<String> warnings = new ArrayList<>();
        if (profile.bodyLength().doubleValue() > 85) {
            warnings.add("Body length is unusually large and may need a custom cut review.");
        }

        return new FitRecommendation(size, cut, adjusted, warnings);
    }
}
