package com.clinic.bmi.classifier;

/**
 * Abstract base for BMI classifiers. Each population group (General/Asian)
 * implements its own classify() logic with its own thresholds.
 * This is the "abstraction" concept in the project.
 */
public abstract class AbstractRiskClassifier {

    /**
     * Classifies a BMI value into a category band.
     * @param bmi the computed BMI value
     * @return one of: "Underweight", "Normal", "Overweight", "Obese"
     */
    public abstract String classify(double bmi);

    /**
     * Returns the waist circumference (cm) above which risk is considered elevated
     * for this population group.
     */
    public abstract double getWaistRiskThreshold();
}
