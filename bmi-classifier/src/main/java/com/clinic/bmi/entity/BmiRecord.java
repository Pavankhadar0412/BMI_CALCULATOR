package com.clinic.bmi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bmi_records")
public class BmiRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double heightCm;
    private double weightKg;
    private double waistCm;
    private String population;

    private double bmi;
    private String bmiCategory;
    private boolean elevatedRisk;
    private String recommendation;
    private String disclaimer;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public BmiRecord() {
        this.createdAt = LocalDateTime.now();
    }

    public BmiRecord(double heightCm, double weightKg, double waistCm, String population,
                     double bmi, String bmiCategory, boolean elevatedRisk,
                     String recommendation, String disclaimer) {
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.waistCm = waistCm;
        this.population = population;
        this.bmi = bmi;
        this.bmiCategory = bmiCategory;
        this.elevatedRisk = elevatedRisk;
        this.recommendation = recommendation;
        this.disclaimer = disclaimer;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getWaistCm() {
        return waistCm;
    }

    public void setWaistCm(double waistCm) {
        this.waistCm = waistCm;
    }

    public String getPopulation() {
        return population;
    }

    public void setPopulation(String population) {
        this.population = population;
    }

    public double getBmi() {
        return bmi;
    }

    public void setBmi(double bmi) {
        this.bmi = bmi;
    }

    public String getBmiCategory() {
        return bmiCategory;
    }

    public void setBmiCategory(String bmiCategory) {
        this.bmiCategory = bmiCategory;
    }

    public boolean isElevatedRisk() {
        return elevatedRisk;
    }

    public void setElevatedRisk(boolean elevatedRisk) {
        this.elevatedRisk = elevatedRisk;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
