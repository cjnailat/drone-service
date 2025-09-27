package com.thedrone.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.thedrone.dto.request.LoadMedicationRequest;
import com.thedrone.dto.request.RegisterDroneRequest;
import com.thedrone.dto.response.DroneAvailabilityResponse;
import com.thedrone.dto.response.DroneBasicResponse;
import com.thedrone.dto.response.DroneDetailedResponse;
import com.thedrone.dto.response.DroneMedicationResponse;
import com.thedrone.enums.DroneState;
import com.thedrone.service.FetchDroneService;
import com.thedrone.service.SaveDroneService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/drones")
@RequiredArgsConstructor
public class DroneController {

    private final SaveDroneService saveDroneService;
    private final FetchDroneService fetchDroneService;

    @PostMapping("/register")
    public ResponseEntity<String> registerDrones(@Valid @RequestBody List<RegisterDroneRequest> rdrs) {
        return ResponseEntity.ok(saveDroneService.registerDrones(rdrs));
    }

    @PostMapping("/{serialOrId}/load")
    public ResponseEntity<String> loadMedicationsToDrone(@PathVariable String serialOrId, @Valid @RequestBody List<LoadMedicationRequest> lmrs) {
        return ResponseEntity.ok(saveDroneService.loadMedicationsToDrone(serialOrId, lmrs));
    }

    @PostMapping("/deliver")
    public ResponseEntity<String> batchDelivery() {
        return ResponseEntity.ok(saveDroneService.deliverMedications());
    }

    @GetMapping("{serialOrId}/medications")
    public ResponseEntity<DroneMedicationResponse> checkMedicationsByDroneSerialOrId(@PathVariable String serialOrId) {
        return ResponseEntity.ok(fetchDroneService.checkMedicationsByDroneSerialOrId(serialOrId));
    }

    @GetMapping("{serialOrId}/available")
    public ResponseEntity<DroneAvailabilityResponse> checkDroneAvailability(@PathVariable String serialOrId) {
        return ResponseEntity.ok(fetchDroneService.checkDroneAvailability(serialOrId));
    }

    @GetMapping
    public ResponseEntity<List<DroneDetailedResponse>> getAllDronesByState(@RequestParam("state") DroneState state) {
        return ResponseEntity.ok(fetchDroneService.getAllDrones(state));
    }

    @GetMapping("/battery-percentage")
    public ResponseEntity<List<DroneBasicResponse>> getDronesBatteryPercentage() {
        return ResponseEntity.ok(fetchDroneService.getDronesBatteryPercentage());
    }



}
