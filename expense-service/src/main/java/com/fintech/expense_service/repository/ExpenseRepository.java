package com.fintech.expense_service.repository;

import com.fintech.expense_service.dto.CategorySummaryDTO;
import com.fintech.expense_service.model.Expense;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List< Expense > findByUserId(Long userId);

    List< Expense > findByUserIdAndCategoryIgnoreCase(Long userId, String category);

    Page< Expense > findByUserId(Long userId, Pageable page);

    List< Expense > findByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate);

    @Query("SELECT COALESCE(SUM(e.amount), 0.0) FROM Expense e WHERE e.userId = :userId")
    Double getTotatExpenseByUserId(@Param("userId") Long userId);

    @Query("SELECT new com.fintech.expense_service.dto.CategorySummaryDTO(e.category, SUM(e.amount)) " +
            "FROM Expense e WHERE e.userId = :userId GROUP BY e.category")
    List<CategorySummaryDTO> getCategoryWiseSummary(@Param("userId") Long userId);
}
