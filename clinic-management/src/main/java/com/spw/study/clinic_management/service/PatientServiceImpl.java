package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Patient;
import com.spw.study.clinic_management.repository.MedicalHistoryRepository;
import com.spw.study.clinic_management.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class PatientServiceImpl implements PatientService{
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private MedicalHistoryRepository medicalMistoryRepository;


    @Override
    public Patient register(Patient patient) {
        patientRepository.findByEmail(patient.getEmail()).ifPresent(p -> {
            throw new RuntimeException("Patient already exist");
        });
        Patient savedPatient = patientRepository.save(patient);
        if(savedPatient.getMedicalHistory() == null){
            MedicalHistory history = new MedicalHistory();
            history.setPatient(savedPatient);
            medicalMistoryRepository.save(history);

            patientRepository.save(savedPatient);
        }
        return savedPatient;
    }

    @Override
    public Patient login(String email, String password) {
        Patient patient = patientRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Patient not found"));

        if (!patient.getPassword().equals(password)){
            throw new RuntimeException("Invalid Credentials");
        }
        return patient;
    }

    @Override
    public MedicalHistory getMedicalHistory(@RequestParam Long patient_id) {
        Patient patient = patientRepository.findById(patient_id).orElseThrow(() -> new RuntimeException("Patient not found"));

        return patient.getMedicalHistory();
    }

    @Override
    public Patient getPatientById(Long patientId) {
        return patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));

    }
}
