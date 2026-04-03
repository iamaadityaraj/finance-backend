package com.aaditya.finance_backend.service;
import com.aaditya.finance_backend.model.*;
import com.aaditya.finance_backend.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FinanceService {
	 private final FinancialRepository repo;

	    public FinanceService(FinancialRepository repo) {
	        this.repo = repo;
	    }

	    public FinancialRecord create(FinancialRecord record) {
	        return repo.save(record);
	    }

	    public List<FinancialRecord> getAll() {
	        return repo.findAll();
	    }

	    public void delete(Long id) {
	        repo.deleteById(id);
	    }

	    public double totalIncome() {
	        return repo.findByType("income")
	                .stream().mapToDouble(FinancialRecord::getAmount).sum();
	    }

	    public double totalExpense() {
	        return repo.findByType("expense")
	                .stream().mapToDouble(FinancialRecord::getAmount).sum();
	    }
}
