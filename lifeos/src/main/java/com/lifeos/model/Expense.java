package com.lifeos.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String category;

    @Column
    private String description;

    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    // ── Constructors ──────────────────────────────────────────────────────────
    public Expense() {}

    public Expense(BigDecimal amount, String category, String description, LocalDate expenseDate) {
        this.amount      = amount;
        this.category    = category;
        this.description = description;
        this.expenseDate = expenseDate;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public Long       getId()                       { return id; }
    public void       setId(Long id)                { this.id = id; }

    public BigDecimal getAmount()                   { return amount; }
    public void       setAmount(BigDecimal a)        { this.amount = a; }

    public String     getCategory()                 { return category; }
    public void       setCategory(String c)         { this.category = c; }

    public String     getDescription()              { return description; }
    public void       setDescription(String d)      { this.description = d; }

    public LocalDate  getExpenseDate()              { return expenseDate; }
    public void       setExpenseDate(LocalDate d)   { this.expenseDate = d; }
}
