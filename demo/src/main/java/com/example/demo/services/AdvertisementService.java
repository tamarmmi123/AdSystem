package com.example.demo.services;

import com.example.demo.entities.Advertisement;
import java.util.Optional;

public interface AdvertisementService {
    Advertisement save(Advertisement ad);
    Optional<Advertisement> findById(Long id);
    Optional<Advertisement> findActiveAdvertisementByArea(int area);
    Optional<String> findActiveAdvertisementImageByArea(int area);
    void deleteAll();
}