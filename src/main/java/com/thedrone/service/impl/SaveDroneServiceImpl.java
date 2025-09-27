package com.thedrone.service.impl;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.thedrone.dto.request.LoadMedicationRequest;
import com.thedrone.dto.request.RegisterDroneRequest;
import com.thedrone.enums.DroneState;
import com.thedrone.exception.BadRequestException;
import com.thedrone.mapper.DroneMapper;
import com.thedrone.model.Drone;
import com.thedrone.model.Medication;
import com.thedrone.repository.FetchDroneRepository;
import com.thedrone.repository.SaveDroneRepository;
import com.thedrone.service.SaveDroneService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SaveDroneServiceImpl implements SaveDroneService {

    private final FetchDroneRepository fetchDroneRepository;
    private final SaveDroneRepository saveDroneRepository;
    private final DroneMapper droneMapper;

    //Registering a drone
    @Transactional
    @Override
    public String registerDrones(List<RegisterDroneRequest> rdrs) {
        List<Drone> drones = rdrs.stream().map(rdr -> droneMapper.toDrone(rdr)).toList();
        saveDroneRepository.saveAll(drones);
        return "Successful registration.";
    }

    //Loading a drone with medication
    @Transactional
    @Override
    public String loadMedicationsToDrone(String serialOrId, List<LoadMedicationRequest> lmrs) {
        if(lmrs == null || lmrs.isEmpty()) {
            throw new BadRequestException("No medications to load.");
        }

        Drone drone = fetchDroneRepository.getDroneBySerialOrId(serialOrId)
            .orElseThrow(() -> new EntityNotFoundException("Unable to load medications: Drone not found."));

        if(drone.getBatteryPercentage() < 25) {
            throw new BadRequestException("Battery is below 25%.");
        }

        AtomicInteger totalWeightToLoad = new AtomicInteger(0);
        List<Medication> toLoadMedications = lmrs.stream().map(medication ->  {
            totalWeightToLoad.addAndGet(medication.getWeight());
            return droneMapper.toMedication(medication);
        }).toList();

        int currentLoadedWeight = drone.getMedications().stream().mapToInt(Medication::getWeight).sum();
        if((currentLoadedWeight + totalWeightToLoad.get()) > drone.getWeightLimit()) {
            throw new BadRequestException("Total weight exceeds the drone's limit.");
        }

        //Start loading the medications
        drone.setState(DroneState.LOADING);
        saveDroneRepository.saveOrUpdateDrone(drone);

        drone.addMedications(toLoadMedications);

        //Done loading the medications
        drone.setState(DroneState.LOADED);
        saveDroneRepository.saveOrUpdateDrone(drone);
        return drone.getId();
    }

    //All loaded drones to deliver medications
    @Override
    public String deliverMedications() {
        List<Drone> loadedDrones = fetchDroneRepository.findByState(DroneState.LOADED);

        for(Drone drone : loadedDrones) {
            drone.setState(DroneState.DELIVERING);
            saveDroneRepository.save(drone);
        }
        return "Items Delivered!";
    }
}
