package com.thedrone.service;

import java.util.List;

import com.thedrone.dto.request.LoadMedicationRequest;
import com.thedrone.dto.request.RegisterDroneRequest;

public interface SaveDroneService {
    String registerDrones(List<RegisterDroneRequest> rdrs);
    String loadMedicationsToDrone(String serialOrId, List<LoadMedicationRequest> lmrs);
    String deliverMedications();
}
