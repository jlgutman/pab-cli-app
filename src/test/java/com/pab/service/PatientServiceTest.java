package com.pab.service;

import com.pab.model.Patient;
import com.pab.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class PatientServiceTest {

    private PatientService patientService;

    @BeforeEach
    void setUp() {
        patientService = new PatientService(new PatientRepository());
    }

    @Test
    void returnsFivePatients() {
        assertThat(patientService.getPatientsOrderedByAgeDesc()).hasSize(5);
    }

    @Test
    void sortedByAgeDescending() {
        List<Patient> patients = patientService.getPatientsOrderedByAgeDesc();
        for (int i = 0; i < patients.size() - 1; i++) {
            assertThat(patients.get(i).getAge())
                .isGreaterThanOrEqualTo(patients.get(i + 1).getAge());
        }
    }

    @Test
    void oldestPatientIsFirst() {
        Patient first = patientService.getPatientsOrderedByAgeDesc().get(0);
        assertThat(first.getFirstName()).isEqualTo("Mary");
        assertThat(first.getLastName()).isEqualTo("Washington");
    }

    @Test
    void youngestPatientIsLast() {
        List<Patient> patients = patientService.getPatientsOrderedByAgeDesc();
        Patient last = patients.get(patients.size() - 1);
        assertThat(last.getFirstName()).isEqualTo("Marcus");
        assertThat(last.getLastName()).isEqualTo("Garvey");
    }
}
