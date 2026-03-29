package com.jpa.med.Hospital_management.service;


import com.jpa.med.Hospital_management.entity.Patient;
import com.jpa.med.Hospital_management.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService() {
        patientRepository = null;
    }

    public Patient getPatientById(Long id) {
        Patient p1 = patientRepository.findById ( id ).orElseThrow ();

        Patient p2 = patientRepository.findById ( id ).orElseThrow ();
        return p1;
    }

}
