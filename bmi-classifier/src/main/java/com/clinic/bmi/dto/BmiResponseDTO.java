package com.clinic.bmi.dto;

public class BmiResponseDTO {

    private double bmi;
    private String bmiCategory;
    private boolean elevatedRisk;
    private String recommendation;
    private String disclaimer;

    public BmiResponseDTO() {
    }

    public BmiResponseDTO(double bmi,
                          String bmiCategory,
                          boolean elevatedRisk,
                          String recommendation,
                          String disclaimer) {
        this.bmi = bmi;
        this.bmiCategory = bmiCategory;
        this.elevatedRisk = elevatedRisk;
        this.recommendation = recommendation;
        this.disclaimer = disclaimer;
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

    @Override
    public String toString() {
        return "BmiResponseDTO{" +
                "bmi=" + bmi +
                ", bmiCategory='" + bmiCategory + '\'' +
                ", elevatedRisk=" + elevatedRisk +
                ", recommendation='" + recommendation + '\'' +
                ", disclaimer='" + disclaimer + '\'' +
                '}';
    }
}