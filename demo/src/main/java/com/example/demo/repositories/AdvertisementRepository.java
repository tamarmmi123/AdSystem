package com.example.demo.repositories;

import com.example.demo.entities.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdvertisementRepository extends JpaRepository<Advertisement, Long> {
    Optional<Advertisement> findTopByAreaAndActiveTrueOrderByDisplaysAsc(int area);
    Optional<Advertisement> findById(Long id);
}

