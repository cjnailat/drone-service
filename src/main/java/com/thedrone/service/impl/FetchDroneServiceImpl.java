package com.thedrone.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.thedrone.dto.response.DroneAvailabilityResponse;
import com.thedrone.dto.response.DroneBasicResponse;
import com.thedrone.dto.response.DroneDetailedResponse;
import com.thedrone.dto.response.DroneMedicationResponse;
import com.thedrone.enums.DroneState;
import com.thedrone.mapper.DroneMapper;
import com.thedrone.model.Drone;
import com.thedrone.repository.FetchDroneRepository;
import com.thedrone.service.FetchDroneService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FetchDroneServiceImpl implements FetchDroneService {
    
    private final FetchDroneRepository fetchDroneRepository;
    private final DroneMapper droneMapper;

    //Checking loaded medications for a given drone
    @Override
    public DroneMedicationResponse checkMedicationsByDroneSerialOrId(String serialOrId) {
        Drone drone = fetchDroneRepository.getDroneBySerialOrId(serialOrId)
            .orElseThrow(() -> new EntityNotFoundException("Drone not found."));
        return droneMapper.toDroneMedicationResponse(drone);
    }

     //Check drone availability for loading
    @Override
    public DroneAvailabilityResponse checkDroneAvailability(String serialOrId) {
        Drone drone = fetchDroneRepository.getDroneBySerialOrId(serialOrId)
            .orElseThrow(() -> new EntityNotFoundException("Drone not found."));
        return droneMapper.toDroneAvailabilityResponse(drone);
    }


    //Check all drones by state
    @Override
    public List<DroneDetailedResponse> getAllDrones(DroneState state) {
        List<Drone> drones = fetchDroneRepository.findByState(state);
        return drones.stream().map(drone -> droneMapper.toDetailedResponse(drone)).toList();
    }

    //Check drone information (Battery) 
    @Override
    public List<DroneBasicResponse> getDronesBatteryPercentage() {
        List<Drone> drones = fetchDroneRepository.findAll();
        return drones.stream().map(drone -> droneMapper.toBasicResponse(drone)).toList();
    }

}
