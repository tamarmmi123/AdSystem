package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Advertisement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate createdAt = LocalDate.now();
    private String customerEmail;
    private String packageName;
    private int displays = 0;
    private int area;
    private boolean active = true;

    // constructors, getters, setters
    public Advertisement() {}

    public Advertisement(String customerEmail, String packageName, int area) {
        this.customerEmail = customerEmail;
        this.packageName = packageName;
        this.area = area;
    }

    public Long getId() { return id; }
    public LocalDate getCreatedAt() { return createdAt; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }
    public int getDisplays() { return displays; }
    public void setDisplays(int displays) { this.displays = displays; }
    public int getArea() { return area; }
    public void setArea(int area) { this.area = area; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
