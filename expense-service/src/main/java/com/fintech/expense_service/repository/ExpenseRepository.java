package com.fintech.expense_service.repository;

import com.fintech.expense_service.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
