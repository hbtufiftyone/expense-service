package com.fintech.expense_service.controller;

import com.fintech.expense_service.dto.ExpenseRequestDTO;
import com.fintech.expense_service.dto.ExpenseResponseDTO;
import com.fintech.expense_service.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @Valid @RequestBody ExpenseRequestDTO requestDTO) { // 👈 @Valid aur DTO lag gaya

        ExpenseResponseDTO savedExpense = expenseService.saveExpense(requestDTO);
        return ResponseEntity.ok(savedExpense);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {
        List<ExpenseResponseDTO> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }
}