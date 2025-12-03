package com.cleaning.backend.repository;

import com.cleaning.backend.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ServiceRepository extends JpaRepository<Service, Long> {}