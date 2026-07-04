package com.clinic.bmi.repository;

import com.clinic.bmi.entity.BmiRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BmiRecordRepository extends JpaRepository<BmiRecord, Long> {
    List<BmiRecord> findByPopulation(String population);
    List<BmiRecord> findByBmiCategory(String bmiCategory);
    List<BmiRecord> findByElevatedRisk(boolean elevatedRisk);
}
