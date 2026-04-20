package com.spw.study.clinic_management.controller;

import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Patient;
import com.spw.study.clinic_management.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/register")
    public Patient registerPatient(@RequestBody Patient patient){

        return patientService.register(patient);

    }

    @PostMapping("/login")
    public Patient login(@RequestParam String email, @RequestParam String password){
        return patientService.login(email,password);
    }

    @GetMapping("/history/{patient_id}")
    public MedicalHistory getMidicalHistory(@PathVariable Long patient_id){
        return patientService.getMedicalHistory(patient_id);
    }
}
