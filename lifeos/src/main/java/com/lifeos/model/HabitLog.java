package com.lifeos.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "habit_logs",
       uniqueConstraints = @UniqueConstraint(columnNames = {"habit_id", "log_date"}))
public class HabitLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "habit_id", nullable = false)
    private Long habitId;

    @Column(name = "log_date", nullable = false)
    private LocalDate logDate;

    @Column(nullable = false)
    private boolean completed;

    // ── Constructors ──────────────────────────────────────────────────────────
    public HabitLog() {}

    public HabitLog(Long habitId, LocalDate logDate, boolean completed) {
        this.habitId   = habitId;
        this.logDate   = logDate;
        this.completed = completed;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public Long      getId()                    { return id; }
    public void      setId(Long id)             { this.id = id; }

    public Long      getHabitId()               { return habitId; }
    public void      setHabitId(Long habitId)   { this.habitId = habitId; }

    public LocalDate getLogDate()               { return logDate; }
    public void      setLogDate(LocalDate d)    { this.logDate = d; }

    public boolean   isCompleted()              { return completed; }
    public void      setCompleted(boolean c)    { this.completed = c; }
}
