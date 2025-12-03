package com.cleaning.backend.controller;

import com.cleaning.backend.entity.Service;
import com.cleaning.backend.repository.ServiceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/services")
public class ServiceController {


    private final ServiceRepository serviceRepository;


    public ServiceController(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }


    @GetMapping
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }
}
