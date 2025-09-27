package com.thedrone.scheduler;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.thedrone.enums.DroneState;
import com.thedrone.model.Drone;
import com.thedrone.repository.FetchDroneRepository;
import com.thedrone.repository.SaveDroneRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DroneStateScheduler {

    private final FetchDroneRepository fetchDroneRepository;
    private final SaveDroneRepository saveDroneRepository;

    @Transactional
    @Scheduled(fixedRate = 10000)
    public void updateDroneState() {
        List<Drone> deliveringDrones = fetchDroneRepository.findByState(DroneState.DELIVERING);

        //Change state: DELIVERING -> DELIVERED
        for(Drone drone : deliveringDrones) {
            drone.setState(DroneState.DELIVERED);
            drone.getMedications().clear();
            saveDroneRepository.save(drone);
        }

        //Change state: DELIVERED -> RETURNING
        List<Drone> deliveredDrones = fetchDroneRepository.findByState(DroneState.DELIVERED);
        for(Drone drone : deliveredDrones) {
            int currentBatteryPercentage = drone.getBatteryPercentage();
            drone.setState(DroneState.RETURNING);
            drone.setBatteryPercentage(currentBatteryPercentage - (int) (Math.random() * 4)); //Reduce battery percentage by random number range from 1-3
            saveDroneRepository.save(drone);
        }

        //Change state: RETURNING -> IDLE
        List<Drone> returningDrones = fetchDroneRepository.findByState(DroneState.RETURNING);
        for(Drone drone : returningDrones) {
            drone.setState(DroneState.IDLE);
            saveDroneRepository.save(drone);
        }
    }

}
