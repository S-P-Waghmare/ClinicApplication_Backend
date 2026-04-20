package com.spw.study.clinic_management.controller;

import com.spw.study.clinic_management.entity.Appointment;
import com.spw.study.clinic_management.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/book")
    public Appointment book(@RequestParam Long patientID, @RequestParam Long doctorId,@RequestParam String date, @RequestParam String time){

        return appointmentService.bookAppointment(patientID,doctorId,LocalDate.parse(date),LocalTime.parse(time));
    }

@GetMapping("/patient/{id}")
    public List<Appointment> getPatientAppointments(@PathVariable Long id){
        return appointmentService.getPatientsAppointment(id);
    }
}
