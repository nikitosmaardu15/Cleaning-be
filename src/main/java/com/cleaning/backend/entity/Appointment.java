package com.cleaning.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Setter
@Getter
@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String clientName;
    private String phone;
    private String email;


    @ManyToOne
    @JoinColumn(name = "service_id")
    private Service service;

    private LocalDate date;
    private String timeSlot;
    private String status = "pending";

    private LocalDateTime createdAt = LocalDateTime.now();

}