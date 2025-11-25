package com.example.demo.repositories;

import com.example.demo.entities.AdPackage;
import org.springframework.data.repository.CrudRepository;

public interface PackageRepository extends CrudRepository<AdPackage, String> {
}
