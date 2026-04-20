package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.Appointment;
import com.spw.study.clinic_management.entity.Doctor;
import com.spw.study.clinic_management.entity.Patient;
import com.spw.study.clinic_management.repository.AppointmentRepository;
import com.spw.study.clinic_management.repository.DoctorRepository;
import com.spw.study.clinic_management.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService{
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date, LocalTime time) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new RuntimeException("Patient not found"));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found"));

        List<Appointment> doctorsAppointment = appointmentRepository.findByDoctorId(doctorId);

        boolean isSlotBooked =  doctorsAppointment.stream().anyMatch(a -> a.getAppointmentDate().equals(date) && a.getAppointmentTime().equals(time));

        if(isSlotBooked){
            throw new RuntimeException("Slot already booked");
        }
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> getPatientsAppointment(Long patientID) {
        return appointmentRepository.findByPatientId(patientID);
    }

    @Override
    public List<Appointment> getDoctorsAppointment(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
}
