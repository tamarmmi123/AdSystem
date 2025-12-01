package com.example.demo.services;

import com.example.demo.entities.Advertisement;
import com.example.demo.repositories.AdvertisementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class AdvertisementServiceImpl implements AdvertisementService {

    private final AdvertisementRepository repo;

    public AdvertisementServiceImpl(AdvertisementRepository repo) {
        this.repo = repo;
    }

    @Override
    public Advertisement save(Advertisement ad) {
        return repo.save(ad);
    }

    @Override
    public Optional<Advertisement> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public Optional<Advertisement> findActiveAdvertisementByArea(int area) {
        Optional<Advertisement> opt = repo.findTopByAreaAndActiveTrueOrderByDisplaysAsc(area);
        if (opt.isPresent()) {
            Advertisement ad = opt.get();

            if (isAdvertisementValid(ad)) {
                ad.setDisplays(ad.getDisplays() + 1);
                repo.save(ad);
                System.out.println("Ad " + ad.getId() + " displayed (displays: " + ad.getDisplays() + "/" + ad.getMaxDisplays() + ")");
                return opt;
            } else {
                ad.setActive(false);
                repo.save(ad);
                System.out.println("Ad " + ad.getId() + " expired and deactivated (reached limit: displays=" + ad.getDisplays() + "/" + ad.getMaxDisplays() + ", days=" + java.time.temporal.ChronoUnit.DAYS.between(ad.getCreatedAt(), java.time.LocalDate.now()) + "/" + ad.getMaxDays() + ")");
                return Optional.empty();
            }
        }
        return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<String> findActiveAdvertisementImageByArea(int area) {
        Optional<Advertisement> opt = findActiveAdvertisementByArea(area);
        return opt.map(Advertisement::getImageFilename);
    }

    private boolean isAdvertisementValid(Advertisement ad) {
        // Check displays limit
        if (ad.getDisplays() >= ad.getMaxDisplays()) {
            return false;
        }

        // Check days limit
        long daysSinceCreation = ChronoUnit.DAYS.between(ad.getCreatedAt(), LocalDate.now());
        if (daysSinceCreation >= ad.getMaxDays()) {
            return false;
        }

        return true;
    }

    @Override
    @Transactional
    public void deleteAll() {
        repo.deleteAll();
    }
}