package com.cleaning.backend.repository;

import com.cleaning.backend.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}