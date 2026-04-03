package com.aaditya.finance_backend.controller;

import com.aaditya.finance_backend.model.*;
import com.aaditya.finance_backend.service.FinanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

    private final FinanceService service;

    public FinanceController(FinanceService service) {
        this.service = service;
    }

    // 🔹 Mock user (for testing)
    private User getCurrentUser() {
        User user = new User();
        user.setRole(Role.ADMIN); // change to VIEWER / ANALYST to test
        return user;
    }

    // ✅ CREATE (Only ADMIN)
    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record) {

        User user = getCurrentUser();

        if (!user.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Access Denied");
        }

        return service.create(record);
    }

    // ✅ READ (All roles)
    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    // ✅ DELETE (Only ADMIN)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        User user = getCurrentUser();

        if (!user.getRole().equals(Role.ADMIN)) {
            throw new RuntimeException("Access Denied");
        }

        service.delete(id);
    }

    // ✅ SUMMARY (ADMIN + ANALYST)
    @GetMapping("/summary")
    public String summary() {

        User user = getCurrentUser();

        if (user.getRole().equals(Role.VIEWER)) {
            throw new RuntimeException("Access Denied");
        }

        return "Income: " + service.totalIncome() +
                ", Expense: " + service.totalExpense();
    }
}