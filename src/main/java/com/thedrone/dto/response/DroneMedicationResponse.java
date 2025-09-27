package com.thedrone.dto.response;

import java.util.List;

import com.thedrone.model.Medication;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DroneMedicationResponse {
    
    private String id;
    private String serialNumber;
    private List<Medication> medications;
}
