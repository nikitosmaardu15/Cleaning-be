package com.cleaning.backend.controller;

import com.cleaning.backend.entity.Appointment;
import com.cleaning.backend.repository.AppointmentRepository;
import com.cleaning.backend.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {


    private final AppointmentRepository appointmentRepository;
    private final ServiceRepository serviceRepository;


    public AppointmentController(AppointmentRepository appointmentRepository, ServiceRepository serviceRepository) {
        this.appointmentRepository = appointmentRepository;
        this.serviceRepository = serviceRepository;
    }


    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }


    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return appointmentRepository.save(appointment);
    }
}
