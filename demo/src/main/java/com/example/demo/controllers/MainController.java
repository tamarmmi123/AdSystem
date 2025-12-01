package com.example.demo.controllers;

import com.example.demo.entities.AdPackage;
import com.example.demo.entities.Advertisement;
import com.example.demo.entities.Customer;
import com.example.demo.services.AdvertisementService;
import com.example.demo.services.CustomerService;
import com.example.demo.services.PackageService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.PostConstruct;

@RestController
@RequestMapping("/api")
public class MainController {

    private final CustomerService customerService;
    private final AdvertisementService adService;
    private final PackageService packageService;
    private final Path imagesDir;

    public MainController(CustomerService customerService, AdvertisementService adService, PackageService packageService) {
        this.customerService = customerService;
        this.adService = adService;
        this.packageService = packageService;
        this.imagesDir = Paths.get(System.getProperty("user.dir"), "images").toAbsolutePath().normalize();
    }

    @PostConstruct
    public void initializePackages() {
        if (packageService.findAll().isEmpty()) {
            packageService.save(new AdPackage("Basic", 5, 7));
            packageService.save(new AdPackage("Standard", 500, 30));
            packageService.save(new AdPackage("Premium", 1000, 90));
            packageService.save(new AdPackage("Enterprise", 5000, 365));
        }
    }

    @PostMapping("/customer")
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    @PostMapping(value = "/ad", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> uploadAd(
            @RequestPart("file") MultipartFile file,
            @RequestParam("area") int area,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam("packageName") String packageName) {
        try {
            if (file == null || file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("status", "error", "message", "file is required"));
            }

            // Get package details
            AdPackage pkg = packageService.findById(packageName).orElseThrow(() ->
                new RuntimeException("Package not found: " + packageName));

            Advertisement ad = new Advertisement();
            ad.setArea(area);
            ad.setActive(true);
            ad.setDisplays(0);
            ad.setCustomerEmail(email != null ? email : "anonymous@example.com");
            ad.setMaxDisplays(pkg.getMaxDisplays());
            ad.setMaxDays(pkg.getMaxDays());
            Advertisement saved = adService.save(ad);

            String original = Paths.get(file.getOriginalFilename()).getFileName().toString();
            String filename = "ad-" + saved.getId() + "-" + System.currentTimeMillis() + "-" + original;
            Path target = imagesDir.resolve(filename).normalize();

            Files.createDirectories(imagesDir);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            saved.setImageFilename(filename);
            adService.save(saved);

            return ResponseEntity.ok(Map.of("status", "ok", "data", saved));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", "error", "message", e.getMessage()));
        }
    }

    @GetMapping("/ad/{area}")
    public ResponseEntity<?> getAd(@PathVariable int area) {
        Optional<Advertisement> opt = adService.findActiveAdvertisementByArea(area);
        if (opt.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        Advertisement ad = opt.get();
        String imageUrl = "http://localhost:8080/api/ad/" + ad.getId() + "/image";
        return ResponseEntity.ok(Map.of("id", ad.getId(), "area", ad.getArea(), "imageUrl", imageUrl));
    }

    @PostMapping("/login")
    public boolean login(@RequestParam String email, @RequestParam String password) {
        var optionalCustomer = customerService.find(email);
        if (optionalCustomer.isEmpty()) {
            return false;
        }
        Customer customer = optionalCustomer.get();
        return customer.getPassword().equals(password);
    }

    @PostMapping("/register")
    public boolean register(@RequestParam String email, @RequestParam String name, @RequestParam String password) {
        if (customerService.exists(email)) {
            return false;
        }
        Customer customer = new Customer(email, name, password);
        customerService.save(customer);
        return true;
    }

    @DeleteMapping("/ads")
    public ResponseEntity<?> deleteAllAds() {
        try {
            adService.deleteAll();
            return ResponseEntity.ok(Map.of("message", "All ads deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to delete ads: " + e.getMessage()));
        }
    }

    @GetMapping("/packages")
    public List<AdPackage> getAllPackages() {
        return packageService.findAll();
    }

    @GetMapping("/packages/{name}")
    public ResponseEntity<?> getPackage(@PathVariable String name) {
        var pkg = packageService.findById(name);
        if (pkg.isPresent()) {
            return ResponseEntity.ok(pkg.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/packages")
    public AdPackage createPackage(@RequestBody AdPackage adPackage) {
        return packageService.save(adPackage);
    }

    @DeleteMapping("/packages/{name}")
    public ResponseEntity<?> deletePackage(@PathVariable String name) {
        if (packageService.findById(name).isPresent()) {
            packageService.deleteById(name);
            return ResponseEntity.ok(Map.of("message", "Package deleted successfully"));
        }
        return ResponseEntity.notFound().build();
    }
}
