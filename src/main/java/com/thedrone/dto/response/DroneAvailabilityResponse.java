package com.thedrone.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DroneAvailabilityResponse {

    private String id;
    private String serialNumber;
    private boolean isAvailable;
}
