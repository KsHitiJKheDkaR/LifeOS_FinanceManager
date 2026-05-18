package com.lifeos.service;

import com.lifeos.model.Expense;
import com.lifeos.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepo;

    public ExpenseService(ExpenseRepository expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    public List<Expense> getAllExpenses() {
        return expenseRepo.findAllByOrderByExpenseDateDesc();
    }

    public List<Expense> getExpensesBetween(LocalDate from, LocalDate to) {
        return expenseRepo.findByExpenseDateBetweenOrderByExpenseDateDesc(from, to);
    }

    public Expense addExpense(Expense expense) {
        return expenseRepo.save(expense);
    }

    public void deleteExpense(Long id) {
        expenseRepo.deleteById(id);
    }
}
