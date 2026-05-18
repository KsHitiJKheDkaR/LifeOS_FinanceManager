package com.lifeos.repository;

import com.lifeos.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HabitRepository extends JpaRepository<Habit, Long> {
    // JpaRepository provides: findAll, findById, save, deleteById, etc.
}
