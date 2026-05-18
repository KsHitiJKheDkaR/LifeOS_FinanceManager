package com.lifeos.controller;

import com.lifeos.model.Habit;
import com.lifeos.model.HabitLog;
import com.lifeos.service.HabitService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/habits")
@CrossOrigin(origins = "*")
public class HabitController {

    private final HabitService habitService;

    public HabitController(HabitService habitService) {
        this.habitService = habitService;
    }

    // ── GET /api/habits ───────────────────────────────────────────────────────
    // Returns all habits
    @GetMapping
    public List<Habit> getAllHabits() {
        return habitService.getAllHabits();
    }

    // ── POST /api/habits ──────────────────────────────────────────────────────
    // Create a new habit
    @PostMapping
    public Habit createHabit(@RequestBody Habit habit) {
        return habitService.saveHabit(habit);
    }

    // ── PUT /api/habits/{id} ──────────────────────────────────────────────────
    // Update habit name/icon/target
    @PutMapping("/{id}")
    public Habit updateHabit(@PathVariable Long id, @RequestBody Habit habit) {
        return habitService.updateHabit(id, habit);
    }

    // ── DELETE /api/habits/{id} ───────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHabit(@PathVariable Long id) {
        habitService.deleteHabit(id);
        return ResponseEntity.noContent().build();
    }

    // ── GET /api/habits/logs?from=2025-04-14&to=2025-04-20 ───────────────────
    // Returns all habit logs in a date range (used to populate the weekly grid)
    @GetMapping("/logs")
    public List<HabitLog> getLogs(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return habitService.getLogsBetween(from, to);
    }

    // ── POST /api/habits/{habitId}/toggle ─────────────────────────────────────
    // Body: { "date": "2025-04-19" }
    // Toggles the completed state for that habit on that date
    @PostMapping("/{habitId}/toggle")
    public HabitLog toggleDay(
            @PathVariable Long habitId,
            @RequestBody Map<String, String> body) {
        LocalDate date = LocalDate.parse(body.get("date"));
        return habitService.toggleDay(habitId, date);
    }

    // ── GET /api/habits/{habitId}/streak ─────────────────────────────────────
    @GetMapping("/{habitId}/streak")
    public Map<String, Integer> getStreak(@PathVariable Long habitId) {
        return Map.of("streak", habitService.getStreak(habitId));
    }
}
