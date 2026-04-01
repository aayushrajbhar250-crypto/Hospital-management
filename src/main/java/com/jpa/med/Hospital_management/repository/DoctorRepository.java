package com.jpa.med.Hospital_management.repository;

import com.jpa.med.Hospital_management.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
