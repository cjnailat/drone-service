package com.thedrone.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import com.thedrone.dto.request.LoadMedicationRequest;
import com.thedrone.dto.request.RegisterDroneRequest;
import com.thedrone.dto.response.DroneAvailabilityResponse;
import com.thedrone.dto.response.DroneBasicResponse;
import com.thedrone.dto.response.DroneDetailedResponse;
import com.thedrone.dto.response.DroneMedicationResponse;
import com.thedrone.enums.DroneModel;
import com.thedrone.enums.DroneState;
import com.thedrone.model.Drone;
import com.thedrone.model.Medication;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DroneMapper {

    @Mapping(target = "state", defaultExpression = "java(com.thedrone.enums.DroneState.IDLE)")
    @Mapping(target = "weightLimit", source = "model", qualifiedByName="maximumCapacity")
    @Mapping(target = "batteryPercentage", constant = "100")
    Drone toDrone(RegisterDroneRequest rdr);

    Medication toMedication(LoadMedicationRequest lmr);

    DroneBasicResponse toBasicResponse(Drone drone);

    DroneDetailedResponse toDetailedResponse(Drone drone);

    DroneMedicationResponse toDroneMedicationResponse(Drone drone);

    @Mapping(target = "available", source = "drone", qualifiedByName="isAvailable")
    DroneAvailabilityResponse toDroneAvailabilityResponse(Drone drone);

    @Named("maximumCapacity")
    default int getMaximumCapacityByModel(DroneModel droneModel) {
        return switch(droneModel) {
            case Lightweight -> 400;
            case Middleweight -> 600;
            case Cruiserweight -> 800;
            case Heavyweight -> 1000;
        };
    }

    // if idle and 
    @Named("isAvailable")
    default boolean isDroneAvailable(Drone drone) {
        int totalLoadedWeight = drone.getMedications().stream().mapToInt(Medication::getWeight).sum();
        int maximumCapacity = drone.getWeightLimit();
        return (DroneState.IDLE.equals(drone.getState()) && drone.getBatteryPercentage() >= 25) || 
            (DroneState.LOADED.equals(drone.getState()) && totalLoadedWeight < maximumCapacity);
    }
}
