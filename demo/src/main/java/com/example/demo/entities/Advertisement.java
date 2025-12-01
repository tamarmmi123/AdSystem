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
    private int maxDisplays;
    private int maxDays;
    private int displays = 0;
    private int area;
    private boolean active = true;

    @Lob
    @Column(name = "image", columnDefinition = "LONGBLOB")
    private byte[] image;

    @Column(name = "image_filename")
    private String imageFilename;

    public Advertisement() {
    }

    public Advertisement(String customerEmail, int maxDisplays, int maxDays, int area, byte[] image) {
        this.customerEmail = customerEmail;
        this.maxDisplays = maxDisplays;
        this.maxDays = maxDays;
        this.area = area;
        this.image = image;
        this.createdAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }
    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public int getMaxDisplays() {
        return maxDisplays;
    }
    public void setMaxDisplays(int maxDisplays) {
        this.maxDisplays = maxDisplays;
    }

    public int getMaxDays() {
        return maxDays;
    }
    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }

    public int getDisplays() {
        return displays;
    }
    public void setDisplays(int displays) {
        this.displays = displays;
    }

    public int getArea() {
        return area;
    }
    public void setArea(int area) {
        this.area = area;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public byte[] getImage() {
        return image;
    }
    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getImageFilename() {
        return imageFilename;
    }
    public void setImageFilename(String imageFilename) {
        this.imageFilename = imageFilename;
    }
}
