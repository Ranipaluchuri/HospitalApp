package com.abc.Hospital.HospitalApp.Repository;


//package com.abc.Hospital.HospitalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.abc.Hospital.HospitalApp.Entity.HospitalEntity;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity, Long> {
}
