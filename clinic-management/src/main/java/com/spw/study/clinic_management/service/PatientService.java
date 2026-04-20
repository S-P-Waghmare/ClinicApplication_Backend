package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Patient;

public interface PatientService {

    Patient register(Patient patient);
    Patient login(String email, String password);
    MedicalHistory getMedicalHistory(Long patient_id);
    Patient getPatientById(Long patientId);
}
