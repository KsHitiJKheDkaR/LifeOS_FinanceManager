package com.lifeos.controller;

import com.lifeos.model.Expense;
import com.lifeos.service.ExpenseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // ── GET /api/expenses ─────────────────────────────────────────────────────
    // Returns all expenses (newest first)
    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    // ── GET /api/expenses?from=2025-04-14&to=2025-04-20 ──────────────────────
    // Returns expenses within a date range
    @GetMapping("/range")
    public List<Expense> getExpensesByRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return expenseService.getExpensesBetween(from, to);
    }

    // ── POST /api/expenses ────────────────────────────────────────────────────
    // Body: { "amount": 150.0, "category": "food", "description": "Lunch", "expenseDate": "2025-04-19" }
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    // ── DELETE /api/expenses/{id} ─────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
