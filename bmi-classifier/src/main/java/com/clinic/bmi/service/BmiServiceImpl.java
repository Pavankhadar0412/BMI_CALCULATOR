package com.clinic.bmi.service;

import com.clinic.bmi.classifier.AbstractRiskClassifier;
import com.clinic.bmi.classifier.AsianClassifier;
import com.clinic.bmi.classifier.GeneralClassifier;
import com.clinic.bmi.constants.ThresholdConstants;
import com.clinic.bmi.dto.BmiRequestDTO;
import com.clinic.bmi.dto.BmiResponseDTO;
import com.clinic.bmi.entity.BmiRecord;
import com.clinic.bmi.repository.BmiRecordRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Core business logic: unit handling, BMI formula, classifier selection,
 * waist-risk check and recommendation text.
 *
 * GeneralClassifier and AsianClassifier are injected by Spring's IoC container
 * (constructor injection) — this class does not create them with "new".
 */
@Service
public class BmiServiceImpl implements BmiService {

    private static final Logger logger = LoggerFactory.getLogger(BmiServiceImpl.class);

    private final GeneralClassifier generalClassifier;
    private final AsianClassifier asianClassifier;
    private final BmiRecordRepository bmiRecordRepository;

    @Autowired
    public BmiServiceImpl(GeneralClassifier generalClassifier, AsianClassifier asianClassifier,
                          BmiRecordRepository bmiRecordRepository) {
        this.generalClassifier = generalClassifier;
        this.asianClassifier = asianClassifier;
        this.bmiRecordRepository = bmiRecordRepository;
    }

    @Override
    public BmiResponseDTO calculateBmi(BmiRequestDTO request) {

        // ---- basic input validation ----
        if (request.getHeightCm() <= 0 || request.getWeightKg() <= 0 || request.getWaistCm() <= 0) {
            throw new IllegalArgumentException("Height, weight and waist must be positive values.");
        }

        // ---- unit conversion: cm -> m, must use double to avoid integer division ----
        double heightM = request.getHeightCm() / 100.0;

        // ---- BMI formula ----
        double bmi = request.getWeightKg() / (heightM * heightM);
        bmi = Math.round(bmi * 10.0) / 10.0; // round to 1 decimal place

        // ---- choose classifier based on population (IoC-managed beans) ----
        AbstractRiskClassifier classifier = selectClassifier(request.getPopulation());

        // ---- classify BMI band ----
        String category = classifier.classify(bmi);

        // ---- waist circumference + BMI combined risk check ----
        boolean elevatedRisk = isElevatedRisk(request.getWaistCm(), category, classifier);

        // ---- build recommendation text ----
        String recommendation = buildRecommendation(category, elevatedRisk);

        String disclaimer = "This is guidance based on BMI and waist circumference only, "
                + "not a medical diagnosis. Please consult a physician for a full assessment.";

        // Save to database
        BmiRecord record = new BmiRecord(
                request.getHeightCm(),
                request.getWeightKg(),
                request.getWaistCm(),
                request.getPopulation(),
                bmi,
                category,
                elevatedRisk,
                recommendation,
                disclaimer
        );
        
        logger.info("Saving BMI record - Height: {}, Weight: {}, Waist: {}, Population: {}, BMI: {}, Category: {}, Risk: {}",
                record.getHeightCm(), record.getWeightKg(), record.getWaistCm(),
                record.getPopulation(), record.getBmi(), record.getBmiCategory(), record.isElevatedRisk());
        
        BmiRecord savedRecord = bmiRecordRepository.save(record);
        
        logger.info("Saved record with ID: {}", savedRecord.getId());

        return new BmiResponseDTO(bmi, category, elevatedRisk, recommendation, disclaimer);
    }

    private AbstractRiskClassifier selectClassifier(String population) {
        if (population != null && population.equalsIgnoreCase(ThresholdConstants.POPULATION_ASIAN)) {
            return asianClassifier;
        }
        return generalClassifier; // default fallback
    }

    private boolean isElevatedRisk(double waistCm, String category, AbstractRiskClassifier classifier) {
        boolean waistOverThreshold = waistCm > classifier.getWaistRiskThreshold();
        boolean bmiIsRisky = category.equals("Overweight") || category.equals("Obese");
        return waistOverThreshold && bmiIsRisky;
    }

    private String buildRecommendation(String category, boolean elevatedRisk) {
        if (elevatedRisk) {
            return "Elevated metabolic risk detected. Recommend clinical consultation and further screening.";
        }
        switch (category) {
            case "Underweight":
                return "Consider nutritional assessment to reach a healthy weight range.";
            case "Normal":
                return "Maintain current lifestyle with regular activity and balanced diet.";
            case "Overweight":
                return "Recommend lifestyle changes: diet and exercise plan, re-check in follow-up visit.";
            case "Obese":
                return "Recommend structured weight management program and clinical follow-up.";
            default:
                return "Follow up with a healthcare provider for further guidance.";
        }
    }
}
