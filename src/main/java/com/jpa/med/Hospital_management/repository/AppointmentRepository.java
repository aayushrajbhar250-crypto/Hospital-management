package com.jpa.med.Hospital_management.repository;

import com.jpa.med.Hospital_management.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
