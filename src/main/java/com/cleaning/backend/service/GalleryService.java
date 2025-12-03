package com.cleaning.backend.service;

import com.cleaning.backend.entity.GalleryImage;
import com.cleaning.backend.repository.GalleryRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class GalleryService {

    private final GalleryRepository galleryRepository;
    private final Path uploadDir = Paths.get("uploads");

    public GalleryService(GalleryRepository galleryRepository) throws IOException {
        this.galleryRepository = galleryRepository;
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }
    }

    public GalleryImage upload(MultipartFile file, String description) throws IOException {
        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = uploadDir.resolve(filename);
        Files.write(filePath, file.getBytes());

        GalleryImage img = new GalleryImage();
        img.setFilename(filename);
        img.setDescription(description);
        img.setS3Key(filePath.toString());
        return galleryRepository.save(img);
    }

    public Iterable<GalleryImage> getAll() {
        return galleryRepository.findAll();
    }
}
