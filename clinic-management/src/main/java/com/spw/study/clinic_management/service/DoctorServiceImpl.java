package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.Appointment;
import com.spw.study.clinic_management.entity.Doctor;
import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Patient;
import com.spw.study.clinic_management.entity.Prescription;
import com.spw.study.clinic_management.repository.AppointmentRepository;
import com.spw.study.clinic_management.repository.DoctorRepository;
import com.spw.study.clinic_management.repository.MedicalHistoryRepository;
import com.spw.study.clinic_management.repository.PatientRepository;
import com.spw.study.clinic_management.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService{
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;
    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Override
    public Doctor login(String email, String password) {
        Doctor doctor = doctorRepository.findAll().stream()
                .filter(d -> d.getEmail().equals(email)).findFirst().orElseThrow(() ->  new RuntimeException("Doctor not found"));
        if(!doctor.getPassword().equals(password)){
            throw new RuntimeException("Credentials not correct");
        }

        return doctor;

    }

    @Override
    public List<Appointment> getAllAppointment(Long doctorId) {
       return appointmentRepository.findByDoctorId(doctorId);
    }

    @Override
    public MedicalHistory getPatientHistory(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
        return patient.getMedicalHistory();
            }

    @Override
    public MedicalHistory updateMedicaHistory(Long patientId, MedicalHistory history) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));

        MedicalHistory existingHistory = patient.getMedicalHistory();

        existingHistory.setAllergies(history.getAllergies());
        existingHistory.setPastDiseases(history.getPastDiseases());
        existingHistory.setOngoingMedications(history.getOngoingMedications());

        return medicalHistoryRepository.save(existingHistory);
    }

    @Override
    public Prescription addPrescription(Long appointmentId, Prescription prescription) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new RuntimeException("Appointment not found"));
       prescription.setAppointment(appointment);

       Prescription savedPrescription  = prescriptionRepository.save(prescription);

       appointment.setStatus("Completed");
       appointmentRepository.save(appointment);

       return savedPrescription;

    }



}
