package com.abc.Hospital.HospitalApp.Service;


//package com.abc.Hospital.HospitalApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.Hospital.HospitalApp.Entity.HospitalEntity;
import com.abc.Hospital.HospitalApp.Repository.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepository;

    // Create hospital
    public HospitalEntity createHospital(HospitalEntity hospital) {
        return hospitalRepository.save(hospital);
    }

    // Read all hospitals
    public List<HospitalEntity> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    // Read particular hospital
    public Optional<HospitalEntity> getHospitalById(Long id) {
        return hospitalRepository.findById(id);
    }

    // Delete hospital
    public void deleteHospital(Long id) {
        hospitalRepository.deleteById(id);
    }
}
