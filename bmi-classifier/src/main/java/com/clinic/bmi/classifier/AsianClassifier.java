package com.clinic.bmi.classifier;

import com.clinic.bmi.constants.ThresholdConstants;
import org.springframework.stereotype.Component;

/**
 * BMI classifier using adjusted thresholds for the Asian population,
 * which are set lower than the general/WHO standard thresholds.
 */
@Component
public class AsianClassifier extends AbstractRiskClassifier {

    @Override
    public String classify(double bmi) {
        if (bmi < ThresholdConstants.ASIAN_UNDERWEIGHT_MAX) {
            return "Underweight";
        } else if (bmi <= ThresholdConstants.ASIAN_NORMAL_MAX) {
            return "Normal";
        } else if (bmi <= ThresholdConstants.ASIAN_OVERWEIGHT_MAX) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    @Override
    public double getWaistRiskThreshold() {
        return ThresholdConstants.ASIAN_WAIST_RISK_CM;
    }
}
