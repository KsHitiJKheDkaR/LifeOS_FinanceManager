package com.lifeos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.lifeos.service.HabitService;
import com.lifeos.service.TodoService;

@Component
public class DataSeeder implements CommandLineRunner {

    private final HabitService habitService;
    private final TodoService  todoService;

    public DataSeeder(HabitService habitService, TodoService todoService) {
        this.habitService = habitService;
        this.todoService  = todoService;
    }

    @Override
    public void run(String... args) {
        habitService.seedDefaultsIfEmpty();
        todoService.seedDefaultsIfEmpty();
        System.out.println("✅ LifeOS backend started. MySQL connected. Default data seeded.");
    }
}
