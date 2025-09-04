package com.example.demo.services;

import com.example.demo.repository.Patient;
import com.example.demo.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    Logger log = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatientRepository patientRepository;
    

    public List<Patient> getAllPatient(){
        log.info("Aqui estamos en el Service");
        List<Patient> resultPatient = patientRepository.findAll();
        return  resultPatient;
    }
    public void saveOnePatien(Patient p){
        log.info("Subiendo nuevo Patient : {}", p.getFullName());
        patientRepository.save(p);

    }

    
}
