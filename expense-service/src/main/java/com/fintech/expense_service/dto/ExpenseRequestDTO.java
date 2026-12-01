package com.fintech.expense_service.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ExpenseRequestDTO {

    @NotNull(message = "user id can not be null")
    private Long userId;

    @NotNull(message = "title is important")
    private String title;

    @NotNull(message = "amount is important")
    @Min(value = 1, message = "minimum amount should be one")
    private BigDecimal amount;

    @NotNull(message = "Category batana zaroori hai")
    private String category;

    private LocalDate date;

    public ExpenseRequestDTO() {}

    public Long getUserId() {
        return userId;
    }
    public void setUserId (){
        this.userId = userId;
    }
    public String getTitle(){
        return title;
    }
    public void setTitle(){
        this.title = title;
    }
    public BigDecimal getAmount(){
        return amount;
    }

    public void setAmount(){
        this.amount = amount;
    }

    public String getCategory(){
        return category;
    }

    public void setCategory(){
        this.category = category;
    }
    public LocalDate getDate(){
        return date;
    }
    public void setDate(){
        this.date = date;
    }
}
