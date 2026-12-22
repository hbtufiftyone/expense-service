package com.fintech.expense_service.controller;

import com.fintech.expense_service.dto.ExpenseRequestDTO;
import com.fintech.expense_service.dto.ExpenseResponseDTO;
import com.fintech.expense_service.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    @GetMapping("/{id}")
    public ResponseEntity< ExpenseResponseDTO > getExpenseById(@PathVariable Long id){
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity< ExpenseResponseDTO> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDTO requestDTO){
        return ResponseEntity.ok(expenseService.updateExpense(id, requestDTO));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity< List< ExpenseResponseDTO > > getExpensesByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(expenseService.getExpensesByUserId(userId));
    }

    @GetMapping("/user/{userId}/category")
    public ResponseEntity< List< ExpenseResponseDTO > > getExpensesByCategory(
            @PathVariable Long userId,
            @RequestParam String category){
        return ResponseEntity.ok(expenseService.getExpensesByCategory(userId, category));
    }

    @GetMapping("/user/{userid}/date-range")
    public ResponseEntity< List< ExpenseResponseDTO > > getExpensesByDateRange(
            @PathVariable Long userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate){
        return ResponseEntity.ok(expenseService.getExpensesByDateRange(userId, startDate, endDate));
    }

    @GetMapping("/user/{userId}/paged")
    public ResponseEntity<Page< ExpenseResponseDTO >> getExpensesByUserIdPaginated(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "date") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        return ResponseEntity.ok(
                expenseService.getExpensesByUserIdPaginated(userId, page, size, sortBy, sortDir)
        );
    }

    @GetMapping("/user/{userId}/summary")
    public ResponseEntity< Map< String, Object > > getExpenseSummary(@PathVariable Long userId){
        return ResponseEntity.ok(expenseService.getExpenseSummary(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity< Map< String , String > > deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
        Map< String, String > response = new HashMap< String, String>();
        response.put("message", "Expense deleted successfully");
        return ResponseEntity.ok(response);
    }

}