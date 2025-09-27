package com.thedrone.dto.request;

import com.thedrone.enums.DroneModel;
import com.thedrone.enums.DroneState;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDroneRequest {
    
    @Size(max=100)
    private String serialNumber;

    private DroneModel model;

    private DroneState state;

}
