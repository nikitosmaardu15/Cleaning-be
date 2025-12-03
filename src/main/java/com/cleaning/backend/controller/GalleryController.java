package com.cleaning.backend.controller;

import com.cleaning.backend.entity.GalleryImage;
import com.cleaning.backend.service.GalleryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/gallery")
public class GalleryController {

    private final GalleryService galleryService;

    public GalleryController(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

    @GetMapping
    public Iterable<GalleryImage> getAllImages() {
        return galleryService.getAll();
    }

    @PostMapping("/upload")
    public GalleryImage uploadImage(@RequestParam("file") MultipartFile file,
                                    @RequestParam(value = "description", required = false) String description) throws IOException {
        return galleryService.upload(file, description);
    }
}
