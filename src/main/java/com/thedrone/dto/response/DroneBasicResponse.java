package com.thedrone.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DroneBasicResponse {
    
    private String id;
    private String serialNumber;
    private String model;
    private String batteryPercentage;
}
