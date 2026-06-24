package com.abc.Hospital.HospitalApp.Entity;


//package com.abc.Hospital.HospitalApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "hospitals")
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate ID
    private Long hospitalId;

    @NotBlank(message = "Hospital name is required")
    private String hospitalName;

    @NotBlank(message = "Hospital location is required")
    private String hospitalLocation;

    // Constructors
    public HospitalEntity() {}
    public HospitalEntity(Long hospitalId, String hospitalName, String hospitalLocation) {
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.hospitalLocation = hospitalLocation;
    }

    // Getters & Setters
    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getHospitalLocation() { return hospitalLocation; }
    public void setHospitalLocation(String hospitalLocation) { this.hospitalLocation = hospitalLocation; }
}
