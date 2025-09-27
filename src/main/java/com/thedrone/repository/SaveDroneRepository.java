package com.thedrone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thedrone.model.Drone;

@Repository
public interface SaveDroneRepository extends JpaRepository<Drone, String> {
    
    default Drone saveOrUpdateDrone(Drone drone) {
        return save(drone);
    }
}
