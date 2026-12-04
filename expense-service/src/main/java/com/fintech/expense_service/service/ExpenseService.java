package com.fintech.expense_service.service;


import com.fintech.expense_service.dto.ExpenseRequestDTO;
import com.fintech.expense_service.dto.ExpenseResponseDTO;
import com.fintech.expense_service.exception.ResourceNotFoundException;
import com.fintech.expense_service.model.Expense;
import com.fintech.expense_service.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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

    public void deleteExpense(Long id){
        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id" + id));
        expenseRepository.delete(existingExpense);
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
