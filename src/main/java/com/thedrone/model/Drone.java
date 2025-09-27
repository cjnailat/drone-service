package com.thedrone.model;

import java.util.ArrayList;
import java.util.List;

import com.thedrone.enums.DroneModel;
import com.thedrone.enums.DroneState;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "drone")
public class Drone {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "serial_number", unique = true, nullable = false)
    private String serialNumber;

    @Enumerated(EnumType.STRING)
    private DroneModel model;

    @Column(name = "weight_limit")
    private int weightLimit;

    @Column(name = "battery_percentage")
    private int batteryPercentage;

    @Enumerated(EnumType.STRING)
    private DroneState state;

    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "drone_id")
    private List<Medication> medications;

    public void addMedications(List<Medication> medications) {
        if(medications == null) {
            this.medications = new ArrayList<>();
        }
        this.medications.addAll(medications);
    }

}
