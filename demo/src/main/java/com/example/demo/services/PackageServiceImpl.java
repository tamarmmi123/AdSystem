package com.example.demo.services;

import com.example.demo.entities.AdPackage;
import com.example.demo.repositories.PackageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PackageServiceImpl implements PackageService {

    private final PackageRepository repository;

    public PackageServiceImpl(PackageRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AdPackage> findAll() {
        return (List<AdPackage>) repository.findAll();
    }

    @Override
    public Optional<AdPackage> findById(String name) {
        return repository.findById(name);
    }

    @Override
    public AdPackage save(AdPackage adPackage) {
        return repository.save(adPackage);
    }

    @Override
    public void deleteById(String name) {
        repository.deleteById(name);
    }
}
