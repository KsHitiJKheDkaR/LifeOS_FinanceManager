package com.lifeos.repository;

import com.lifeos.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // All expenses ordered newest first
    List<Expense> findAllByOrderByExpenseDateDesc();

    // Expenses within a date range (for weekly/monthly views)
    List<Expense> findByExpenseDateBetweenOrderByExpenseDateDesc(LocalDate from, LocalDate to);
}
