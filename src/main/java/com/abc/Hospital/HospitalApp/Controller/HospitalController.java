package com.abc.Hospital.HospitalApp.Controller;


//package com.abc.Hospital.HospitalApp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.Hospital.HospitalApp.Entity.HospitalEntity;
import com.abc.Hospital.HospitalApp.Service.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // Create hospital
    @PostMapping("/create")
    public HospitalEntity createHospital(@RequestBody HospitalEntity hospital) {
        return hospitalService.createHospital(hospital);
    }

    // Read all hospitals
    @GetMapping("/all")
    public List<HospitalEntity> getAllHospitals() {
        return hospitalService.getAllHospitals();
    }

    // Read particular hospital
    @GetMapping("/{id}")
    public Optional<HospitalEntity> getHospitalById(@PathVariable Long id) {
        return hospitalService.getHospitalById(id);
    }

    // Delete hospital
    @DeleteMapping("/{id}")
    public String deleteHospital(@PathVariable Long id) {
        hospitalService.deleteHospital(id);
        return "Hospital with ID " + id + " deleted successfully!";
    }
}
