package com.clinic.bmi.dto;

public class BmiRequestDTO {

    private double heightCm;
    private double weightKg;
    private double waistCm;
    private String population;

    public BmiRequestDTO() {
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

    @Override
    public String toString() {
        return "BmiRequestDTO{" +
                "heightCm=" + heightCm +
                ", weightKg=" + weightKg +
                ", waistCm=" + waistCm +
                ", population='" + population + '\'' +
                '}';
    }
}