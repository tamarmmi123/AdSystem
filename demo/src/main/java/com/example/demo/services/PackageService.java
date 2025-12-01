package com.example.demo.services;

import com.example.demo.entities.AdPackage;
import java.util.List;
import java.util.Optional;

public interface PackageService {
    List<AdPackage> findAll();
    Optional<AdPackage> findById(String name);
    AdPackage save(AdPackage adPackage);
    void deleteById(String name);
}
