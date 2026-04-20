package com.spw.study.clinic_management.controller;

import com.spw.study.clinic_management.entity.Appointment;
import com.spw.study.clinic_management.entity.Doctor;
import com.spw.study.clinic_management.entity.MedicalHistory;
import com.spw.study.clinic_management.entity.Prescription;
import com.spw.study.clinic_management.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @PostMapping("/login")
    public Doctor login(@RequestParam String email, @RequestParam String password){
        return doctorService.login(email, password);
    }

    @GetMapping("/{doctor_id}/appointments")
    public List<Appointment> getAllAppointments(@PathVariable("doctor_id") Long doctorId){
        return doctorService.getAllAppointment(doctorId);

    }

    @GetMapping("/patientHistory/{patient_id}")
    public MedicalHistory getPatientHistory(@PathVariable ("patient_id") Long patientId){
        return doctorService.getPatientHistory(patientId);
    }

    @PostMapping("/prescription/{appointmentId}")
    public Prescription addPrescription(@PathVariable("appointmentId") Long appointmentId, @RequestBody Prescription prescription){
        return doctorService.addPrescription(appointmentId, prescription);
    }
}
