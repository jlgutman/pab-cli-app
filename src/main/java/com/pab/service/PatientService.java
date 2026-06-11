package com.pab.service;

import com.pab.model.Patient;
import com.pab.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getPatientsOrderedByAgeDesc() {
        return patientRepository.findAll().stream()
                .sorted(Comparator.comparing(Patient::getDateOfBirth))
                .collect(Collectors.toList());
    }
}
