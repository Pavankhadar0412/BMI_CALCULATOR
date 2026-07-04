package com.clinic.bmi.constants;

/**
 * Holds all BMI band thresholds and waist-risk cutoffs as named constants.
 * Keeping them here avoids "magic numbers" scattered in the classifiers/service.
 */
public class ThresholdConstants {

    // ---- General (WHO standard) BMI thresholds ----
    public static final double GENERAL_UNDERWEIGHT_MAX = 18.5;
    public static final double GENERAL_NORMAL_MAX = 24.9;
    public static final double GENERAL_OVERWEIGHT_MAX = 29.9;
    // >= GENERAL_OVERWEIGHT_MAX + 0.1 is OBESE

    // ---- Asian-population adjusted BMI thresholds ----
    public static final double ASIAN_UNDERWEIGHT_MAX = 18.5;
    public static final double ASIAN_NORMAL_MAX = 22.9;
    public static final double ASIAN_OVERWEIGHT_MAX = 27.4;
    // >= ASIAN_OVERWEIGHT_MAX + 0.1 is OBESE

    // ---- Waist circumference risk cutoffs (cm) ----
    public static final double GENERAL_WAIST_RISK_CM = 102.0;
    public static final double ASIAN_WAIST_RISK_CM = 90.0;

    // ---- Population selector values ----
    public static final String POPULATION_ASIAN = "ASIAN";
    public static final String POPULATION_GENERAL = "GENERAL";

    private ThresholdConstants() {
        // utility class, prevent instantiation
    }
}
