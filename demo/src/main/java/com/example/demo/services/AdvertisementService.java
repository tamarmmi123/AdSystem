package com.example.demo.services;

import com.example.demo.entities.Advertisement;
import com.example.demo.entities.AdPackage;
import com.example.demo.repositories.AdvertisementRepository;
import com.example.demo.repositories.PackageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class AdvertisementService {

    private final AdvertisementRepository adRepo;
    private final PackageRepository packageRepo;

    public AdvertisementService(AdvertisementRepository adRepo, PackageRepository packageRepo) {
        this.adRepo = adRepo;
        this.packageRepo = packageRepo;
    }

    public Advertisement save(Advertisement ad) {
        return adRepo.save(ad);
    }

    public String getActiveAd(int area) {
        // Use Optional to avoid null pointer issues
        Optional<Advertisement> optionalAd = adRepo.findFirstByAreaAndActiveTrue(area);

        if (optionalAd.isEmpty()) {
            return ""; // no active ad
        }

        Advertisement ad = optionalAd.get();

        Optional<AdPackage> optionalPkg = packageRepo.findById(ad.getPackageName());
        if (optionalPkg.isEmpty()) {
            return "";
        }

        AdPackage pkg = optionalPkg.get();

        // check max displays or max days
        if (ad.getDisplays() >= pkg.getMaxDisplays() ||
            ad.getCreatedAt().plusDays(pkg.getMaxDays()).isBefore(LocalDate.now())) {
            ad.setActive(false);
            adRepo.save(ad);
            return "";
        }

        // increment display count
        ad.setDisplays(ad.getDisplays() + 1);
        adRepo.save(ad);

        return "ad_" + ad.getId();
    }
}