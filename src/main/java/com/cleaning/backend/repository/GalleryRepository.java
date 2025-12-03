package com.cleaning.backend.repository;

import com.cleaning.backend.entity.GalleryImage;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GalleryRepository extends JpaRepository<GalleryImage, Long> {}