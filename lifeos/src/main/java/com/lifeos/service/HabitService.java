package com.lifeos.service;

import com.lifeos.model.Habit;
import com.lifeos.model.HabitLog;
import com.lifeos.repository.HabitLogRepository;
import com.lifeos.repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HabitService {

    private final HabitRepository    habitRepo;
    private final HabitLogRepository logRepo;

    public HabitService(HabitRepository habitRepo, HabitLogRepository logRepo) {
        this.habitRepo = habitRepo;
        this.logRepo   = logRepo;
    }

    // ── Habits CRUD ───────────────────────────────────────────────────────────

    public List<Habit> getAllHabits() {
        return habitRepo.findAll();
    }

    public Habit saveHabit(Habit habit) {
        return habitRepo.save(habit);
    }

    public Habit updateHabit(Long id, Habit updated) {
        Habit habit = habitRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found: " + id));
        habit.setName(updated.getName());
        habit.setIcon(updated.getIcon());
        habit.setTarget(updated.getTarget());
        return habitRepo.save(habit);
    }

    public void deleteHabit(Long id) {
        habitRepo.deleteById(id);
    }

    // ── Habit Logs ────────────────────────────────────────────────────────────

    /** Returns all logs between two dates (used to populate the week grid) */
    public List<HabitLog> getLogsBetween(LocalDate from, LocalDate to) {
        return logRepo.findByLogDateBetween(from, to);
    }

    /**
     * Toggle: if a log exists for this habit+date → flip completed flag.
     * If no log exists → create one marked completed=true.
     */
    public HabitLog toggleDay(Long habitId, LocalDate date) {
        Optional<HabitLog> existing = logRepo.findByHabitIdAndLogDate(habitId, date);
        if (existing.isPresent()) {
            HabitLog log = existing.get();
            log.setCompleted(!log.isCompleted());
            return logRepo.save(log);
        } else {
            return logRepo.save(new HabitLog(habitId, date, true));
        }
    }

    /** Calculate streak for a habit (consecutive completed days up to today) */
    public int getStreak(Long habitId) {
        List<HabitLog> logs = logRepo.findByHabitIdOrderByLogDateDesc(habitId);
        int streak = 0;
        LocalDate cursor = LocalDate.now();
        for (HabitLog log : logs) {
            if (log.isCompleted() && log.getLogDate().equals(cursor)) {
                streak++;
                cursor = cursor.minusDays(1);
            } else if (log.getLogDate().isBefore(cursor)) {
                break;
            }
        }
        return streak;
    }

    /** Seed default habits on first startup if DB is empty */
    public void seedDefaultsIfEmpty() {
        if (habitRepo.count() == 0) {
            habitRepo.save(new Habit("Early Rise (06:00)", "activity",      7));
            habitRepo.save(new Habit("Deep Work Session",  "brain-circuit", 5));
            habitRepo.save(new Habit("Hydration (3L)",     "droplets",      7));
            habitRepo.save(new Habit("Strength Training",  "dumbbell",      5));
            habitRepo.save(new Habit("Reading",            "book-open",     7));
            habitRepo.save(new Habit("Mindfulness",        "sparkles",      7));
            habitRepo.save(new Habit("Zero Sugar",         "ban",           6));
        }
    }
}
