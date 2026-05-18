package com.lifeos.repository;

import com.lifeos.model.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HabitLogRepository extends JpaRepository<HabitLog, Long> {

    // Find all logs between two dates
    List<HabitLog> findByLogDateBetween(LocalDate from, LocalDate to);

    // Find specific habit + date combo (for toggle)
    Optional<HabitLog> findByHabitIdAndLogDate(Long habitId, LocalDate logDate);

    // All logs for one habit (for streak calculation)
    List<HabitLog> findByHabitIdOrderByLogDateDesc(Long habitId);
}
