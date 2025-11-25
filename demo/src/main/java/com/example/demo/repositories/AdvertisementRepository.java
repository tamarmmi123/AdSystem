package com.example.demo.repositories;

import com.example.demo.entities.Advertisement;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

public interface AdvertisementRepository extends CrudRepository<Advertisement, Long> {
    Optional<Advertisement> findFirstByAreaAndActiveTrue(int area);
}

