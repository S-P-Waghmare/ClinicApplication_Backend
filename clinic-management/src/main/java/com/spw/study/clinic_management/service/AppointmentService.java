package com.spw.study.clinic_management.service;

import com.spw.study.clinic_management.entity.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentService {

    Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date, LocalTime time);
    List<Appointment> getPatientsAppointment(Long patientID);
    List<Appointment> getDoctorsAppointment(Long doctorId);
}
