package com.example.demo.controllers;

import com.example.demo.entities.Advertisement;
import com.example.demo.services.AdvertisementService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/ad")
public class AdvertisementImageController {

    private final AdvertisementService service;
    private final Path imagesDir;

    public AdvertisementImageController(AdvertisementService service) {
        this.service = service;
        this.imagesDir = Paths.get(System.getProperty("user.dir"), "images").toAbsolutePath().normalize();
        try {
            Files.createDirectories(imagesDir);
        } catch (Exception e) {
            throw new RuntimeException("Could not create images directory: " + imagesDir, e);
        }
    }

    @PostMapping("/{id}/image")
    public ResponseEntity<?> uploadImage(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            Optional<Advertisement> opt = service.findById(id);
            if (opt.isEmpty()) return ResponseEntity.notFound().build();

            String original = Paths.get(file.getOriginalFilename()).getFileName().toString();
            String filename = "ad-" + id + "-" + System.currentTimeMillis() + "-" + original;
            Path target = imagesDir.resolve(filename).normalize();

            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            Advertisement ad = opt.get();
            ad.setImageFilename(filename);
            service.save(ad);

            return ResponseEntity.ok("Uploaded: " + filename);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Upload error: " + e.getMessage());
        }
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<?> getImage(@PathVariable Long id) {
        try {
            Optional<Advertisement> opt = service.findById(id);
            if (opt.isEmpty()) return ResponseEntity.notFound().build();

            String filename = opt.get().getImageFilename();
            if (filename == null) {
                return ResponseEntity.noContent().build();
            }

            Path file = imagesDir.resolve(filename).normalize();
            Resource resource = new UrlResource(file.toUri());
            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }

            String contentType = Files.probeContentType(file);
            if (contentType == null) contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;

            return ResponseEntity.ok()
                    .contentType(org.springframework.http.MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                    .body(resource);
        } catch (MalformedURLException e) {
            return ResponseEntity.status(500).body("File read error");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
