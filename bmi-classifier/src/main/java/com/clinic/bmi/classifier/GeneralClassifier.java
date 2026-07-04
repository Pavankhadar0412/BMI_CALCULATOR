package com.clinic.bmi.classifier;

import com.clinic.bmi.constants.ThresholdConstants;
import org.springframework.stereotype.Component;

/**
 * BMI classifier using standard (WHO) thresholds.
 */
@Component
public class GeneralClassifier extends AbstractRiskClassifier {

    @Override
    public String classify(double bmi) {
        if (bmi < ThresholdConstants.GENERAL_UNDERWEIGHT_MAX) {
            return "Underweight";
        } else if (bmi <= ThresholdConstants.GENERAL_NORMAL_MAX) {
            return "Normal";
        } else if (bmi <= ThresholdConstants.GENERAL_OVERWEIGHT_MAX) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    @Override
    public double getWaistRiskThreshold() {
        return ThresholdConstants.GENERAL_WAIST_RISK_CM;
    }
}
