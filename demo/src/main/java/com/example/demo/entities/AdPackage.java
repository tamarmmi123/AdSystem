package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AdPackage {

    @Id
    private String name;
    private int maxDisplays;
    private int maxDays;

    public AdPackage() {}
    
    public AdPackage(String name, int maxDisplays, int maxDays) {
        this.name = name;
        this.maxDisplays = maxDisplays;
        this.maxDays = maxDays;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMaxDisplays() { return maxDisplays; }
    public void setMaxDisplays(int maxDisplays) { this.maxDisplays = maxDisplays; }

    public int getMaxDays() { return maxDays; }
    public void setMaxDays(int maxDays) { this.maxDays = maxDays; }
}
