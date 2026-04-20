package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.Appointment;
import com.spw.study.clinic_management.entity.Doctor;
import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Prescription;

import java.util.List;

public interface DoctorService {
    Doctor login(String email, String password);
    List<Appointment> getAllAppointment(Long doctorId);
    MedicalHistory getPatientHistory(Long patientId);
    MedicalHistory updateMedicaHistory(Long patientId, MedicalHistory history);
    Prescription addPrescription(Long patient, Prescription prescription);

}
