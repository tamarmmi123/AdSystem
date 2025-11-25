package com.example.demo.controllers;

import com.example.demo.entities.Advertisement;
import com.example.demo.entities.Customer;
import com.example.demo.services.AdvertisementService;
import com.example.demo.services.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MainController {

    private final CustomerService customerService;
    private final AdvertisementService adService;

    public MainController(CustomerService customerService, AdvertisementService adService) {
        this.customerService = customerService;
        this.adService = adService;
    }

    @PostMapping("/customer")
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    @PostMapping("/ad")
    public Advertisement addAd(@RequestBody Advertisement ad) {
        return adService.save(ad);
    }

    @GetMapping("/ad/{area}")
    public String getAd(@PathVariable int area) {
        return adService.getActiveAd(area);
    }

    @GetMapping("/login")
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
}
