package com.thedrone.dto.response;

import com.thedrone.enums.DroneState;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DroneDetailedResponse extends DroneBasicResponse {

    private int weightLimit;
    private DroneState state;
}
