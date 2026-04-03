package com.aaditya.finance_backend.repository;


import com.aaditya.finance_backend.model.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FinancialRepository extends JpaRepository<FinancialRecord, Long> {
    List<FinancialRecord> findByType(String type);
}
