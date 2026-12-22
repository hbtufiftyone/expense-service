package com.fintech.expense_service.controller;

import com.fintech.expense_service.dto.ExpenseRequestDTO;
import com.fintech.expense_service.dto.ExpenseResponseDTO;
import com.fintech.expense_service.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Expense Management", description = "CRUD, Filtering, Pagination, and Analytics APIs for Expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Operation(summary = "Create a new expense", description = "Validates the input and saves a new expense entry for a user")
    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(
            @Valid @RequestBody ExpenseRequestDTO requestDTO) {
        ExpenseResponseDTO savedExpense = expenseService.saveExpense(requestDTO);
        return ResponseEntity.ok(savedExpense);
    }

    @Operation(summary = "Get all expenses", description = "Returns a list of all expenses across all users")
    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {
        List<ExpenseResponseDTO> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    @Operation(summary = "Get expense by ID", description = "Fetches a single expense record using its unique expense ID")
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseById(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @Operation(summary = "Update an existing expense", description = "Updates title, amount, category, and date of an expense by ID")
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDTO requestDTO) {
        return ResponseEntity.ok(expenseService.updateExpense(id, requestDTO));
    }

    @Operation(summary = "Get expenses by user ID", description = "Returns all expenses belonging to a specific user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(expenseService.getExpensesByUserId(userId));
    }

    @Operation(summary = "Filter expenses by category", description = "Returns expenses for a user matching the given category (case-insensitive)")
    @GetMapping("/user/{userId}/category")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByCategory(
            @PathVariable Long userId,
            @RequestParam String category) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(userId, category));
    }

    @Operation(summary = "Filter expenses by date range", description = "Returns expenses for a user between startDate and endDate (inclusive, format: YYYY-MM-DD)")
    @GetMapping("/user/{userId}/date-range")
    public ResponseEntity<List<ExpenseResponseDTO>> getExpensesByDateRange(
            @PathVariable Long userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        return ResponseEntity.ok(expenseService.getExpensesByDateRange(userId, startDate, endDate));
    }

    @Operation(summary = "Get paginated and sorted expenses", description = "Returns a paginated list of expenses for a user with configurable page, size, sortBy, and sortDir")
    @GetMapping("/user/{userId}/paged")
    public ResponseEntity<Page<ExpenseResponseDTO>> getExpensesByUserIdPaginated(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "date") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ResponseEntity.ok(
                expenseService.getExpensesByUserIdPaginated(userId, page, size, sortBy, sortDir)
        );
    }

    @Operation(summary = "Get expense analytics summary", description = "Returns total spending and category-wise breakdown for a user")
    @GetMapping("/user/{userId}/summary")

    public ResponseEntity< Map< String, Object > > getExpenseSummary(@PathVariable Long userId){

        return ResponseEntity.ok(expenseService.getExpenseSummary(userId));

    }

    @Operation(summary = "Delete an expense", description = "Deletes an expense record permanently by its ID")
    @DeleteMapping("/{id}")

    public ResponseEntity< Map< String , String > > deleteExpense(@PathVariable Long id){

        expenseService.deleteExpense(id);

        Map< String, String > response = new HashMap< String, String>();

        response.put("message", "Expense deleted successfully");

        return ResponseEntity.ok(response);

    }


}