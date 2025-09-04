package com.example.demo.controllers;

import com.example.demo.repository.Patient;
import com.example.demo.services.PatientService;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Locale;
import java.util.Random;


@RestController
@RequestMapping("/patients")
public class PatientController {

    Logger log = LoggerFactory.getLogger(PatientController.class);
    @Autowired
    private PatientService patientService;
    private final Faker faker = new Faker(new Locale("es"));
    private final Random random = new Random();
    @GetMapping
    public List<Patient> getAllPatients(){

        log.info("Aqui estamos con una peticion");

        return patientService.getAllPatient();
    }
    @PostMapping("/fakes")
    public Patient createNewPatient(){
        Patient patient = new Patient();
        patient.setFullName(faker.name().fullName());
        patient.setDocument(faker.number().digits(5));
        patient.setAge(10+random.nextInt(70));
        patient.setGender(random.nextBoolean()?"M":"F");
        this.patientService.saveOnePatien(patient);
        return patient;
    }
}