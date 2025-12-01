package com.example.demo.controllers;

import com.example.demo.entities.Advertisement;
import com.example.demo.services.AdvertisementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Map;

@RestController
@RequestMapping("/api/ads")
public class AdvertisementController {

    private final AdvertisementService service;

    public AdvertisementController(AdvertisementService service) {
        this.service = service;
    }

    @GetMapping("/active")
    public ResponseEntity<?> getActive(@RequestParam int area) {
        try {
            Optional<Advertisement> opt = service.findActiveAdvertisementByArea(area);

            if (opt.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            Advertisement ad = opt.get();
            String imageUrl = "http://localhost:8080/api/ad/" + ad.getId() + "/image";;

            return ResponseEntity.ok(Map.of(
                    "id", ad.getId(),
                    "area", ad.getArea(),
                    "imageUrl", imageUrl
            ));

        } catch (Exception e) {
            System.err.println("ERROR in getActive:");
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}