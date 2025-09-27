package com.thedrone.service;

import java.util.List;

import com.thedrone.dto.response.DroneAvailabilityResponse;
import com.thedrone.dto.response.DroneBasicResponse;
import com.thedrone.dto.response.DroneDetailedResponse;
import com.thedrone.dto.response.DroneMedicationResponse;
import com.thedrone.enums.DroneState;

public interface FetchDroneService {
    DroneMedicationResponse checkMedicationsByDroneSerialOrId(String serialOrId);
    DroneAvailabilityResponse checkDroneAvailability(String serialOrId);
    List<DroneDetailedResponse> getAllDrones(DroneState state);
    List<DroneBasicResponse> getDronesBatteryPercentage();
}
