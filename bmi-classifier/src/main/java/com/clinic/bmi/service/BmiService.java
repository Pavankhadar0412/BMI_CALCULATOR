package com.clinic.bmi.service;

import com.clinic.bmi.dto.BmiRequestDTO;
import com.clinic.bmi.dto.BmiResponseDTO;

/**
 * Service contract for BMI calculation.
 * The controller depends on this interface, not the concrete implementation
 * (Spring injects BmiServiceImpl at runtime — this is the IoC/DI point).
 */
public interface BmiService {

    BmiResponseDTO calculateBmi(BmiRequestDTO request);
}
