package com.thedrone.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.thedrone.enums.DroneState;
import com.thedrone.model.Drone;

@Repository
public interface FetchDroneRepository extends JpaRepository<Drone, String> {

    @Query("SELECT d FROM Drone d WHERE id = ?1 OR serialNumber = ?1")
    Optional<Drone> getDroneBySerialOrId(String serialOrId);

    List<Drone> findByState(DroneState state);

}
