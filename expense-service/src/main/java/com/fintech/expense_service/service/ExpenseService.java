package com.fintech.expense_service.service;


import com.fintech.expense_service.dto.CategorySummaryDTO;
import com.fintech.expense_service.dto.ExpenseRequestDTO;
import com.fintech.expense_service.dto.ExpenseResponseDTO;
import com.fintech.expense_service.exception.ResourceNotFoundException;
import com.fintech.expense_service.model.Expense;
import com.fintech.expense_service.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public ExpenseResponseDTO saveExpense(ExpenseRequestDTO requestDTO){
        Expense expense = new Expense();

        expense.setUserId(requestDTO.getUserId());
        expense.setTitle(requestDTO.getTitle());
        expense.setAmount(requestDTO.getAmount());
        expense.setCategory(requestDTO.getCategory());
        expense.setDate(requestDTO.getDate());

        Expense savedExpense = expenseRepository.save(expense);

        return mapToResponseDTO(savedExpense);
    }

    public List<ExpenseResponseDTO> getAllExpenses() {
        List<Expense> expenses = expenseRepository.findAll();
        List<ExpenseResponseDTO> responseList = new ArrayList<>();

        for (Expense expense : expenses) {
            responseList.add(mapToResponseDTO(expense));
        }
        return responseList;
    }

    public ExpenseResponseDTO getExpenseById(Long id){
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id" + id));
        return mapToResponseDTO(expense);
    }

    public ExpenseResponseDTO updateExpense(Long id, ExpenseRequestDTO resourceDTO){
        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id" + id));

        existingExpense.setTitle(resourceDTO.getTitle());
        existingExpense.setAmount(resourceDTO.getAmount());
        existingExpense.setDate(resourceDTO.getDate());
        existingExpense.setCategory(resourceDTO.getCategory());

        Expense updateExpense = expenseRepository.save(existingExpense);
        return mapToResponseDTO(updateExpense);
    }

    public List< ExpenseResponseDTO > getExpensesByUserId(Long userId){
        return expenseRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public Page< ExpenseResponseDTO > getExpensesByUserIdPaginated(Long userId, int page, int size, String sortBy, String sortDir){
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page< Expense > expensePage = expenseRepository.findByUserId(userId, pageable);

        return expensePage.map(this::mapToResponseDTO);
    }

    public List< ExpenseResponseDTO > getExpensesByCategory(Long userId, String category){
        return expenseRepository.findByUserIdAndCategoryIgnoreCase(userId, category)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List< ExpenseResponseDTO > getExpensesByDateRange(Long userId, LocalDate startDate, LocalDate endDate){
        return expenseRepository.findByUserIdAndDateBetween(userId, startDate, endDate)
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public void deleteExpense(Long id){
        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id" + id));
        expenseRepository.delete(existingExpense);
    }

    public Map< String , Object > getExpenseSummary(Long userId){
        Double totalSpent = expenseRepository.getTotatExpenseByUserId(userId);
        List <CategorySummaryDTO> categoryBreakdown = expenseRepository.getCategoryWiseSummary(userId);

        Map< String, Object > summary = new HashMap< String, Object >();

        summary.put("User Id", userId);
        summary.put("total expense", totalSpent);
        summary.put("category breakdown", categoryBreakdown);

        return summary;
    }

    private ExpenseResponseDTO mapToResponseDTO(Expense expense) {
        ExpenseResponseDTO dto = new ExpenseResponseDTO();
        dto.setId(expense.getId());
        dto.setTitle(expense.getTitle());
        dto.setAmount(expense.getAmount());
        dto.setCategory(expense.getCategory());
        dto.setDate(expense.getDate());
        return dto;
    }
}
