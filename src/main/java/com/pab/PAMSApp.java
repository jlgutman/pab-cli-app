package com.pab;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pab.model.Patient;
import com.pab.service.PatientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class PAMSApp implements CommandLineRunner {

    private final PatientService patientService;
    private final ObjectMapper objectMapper;

    public PAMSApp(PatientService patientService, ObjectMapper objectMapper) {
        this.patientService = patientService;
        this.objectMapper = objectMapper;
    }

    public static void main(String[] args) {
        SpringApplication.run(PAMSApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        List<Patient> patients = patientService.getPatientsOrderedByAgeDesc();
        System.out.println(objectMapper.writeValueAsString(patients));
    }
}
