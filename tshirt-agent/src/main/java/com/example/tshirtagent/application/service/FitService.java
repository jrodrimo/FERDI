package com.example.tshirtagent.application.service;

import com.example.tshirtagent.domain.model.MeasurementProfile;
import com.example.tshirtagent.fit.model.FitRecommendation;

public interface FitService {
    FitRecommendation recommend(MeasurementProfile profile, String fitPreference);
}
