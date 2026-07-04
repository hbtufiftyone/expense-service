package com.fintech.expenseservice.controller;

import com.fintech.expense_service.model.Expense;
import com.fintech.expense_service.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService; // 👈 Controller ab sirf Service se baat karega

    // 🚀 POST API - Naya kharcha save karne ke liye
    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense) {
        // Direct repository nahi, service ko order do
        Expense savedExpense = expenseService.saveExpense(expense);
        return ResponseEntity.ok(savedExpense);
    }

    // 🚀 GET API - Saare kharche dekhne ke liye (Naya Add Hua)
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        List<Expense> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }
}