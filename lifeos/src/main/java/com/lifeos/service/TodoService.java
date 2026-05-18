package com.lifeos.service;

import com.lifeos.model.Todo;
import com.lifeos.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepo;

    public TodoService(TodoRepository todoRepo) {
        this.todoRepo = todoRepo;
    }

    public List<Todo> getAllTodos() {
        return todoRepo.findAll();
    }

    public Todo saveTodo(Todo todo) {
        return todoRepo.save(todo);
    }

    public Todo updateTodo(Long id, Todo updated) {
        Todo todo = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found: " + id));
        todo.setText(updated.getText());
        todo.setDone(updated.isDone());
        return todoRepo.save(todo);
    }

    public void deleteTodo(Long id) {
        todoRepo.deleteById(id);
    }

    /** Seed 3 empty todos on first startup */
    public void seedDefaultsIfEmpty() {
        if (todoRepo.count() == 0) {
            todoRepo.save(new Todo("", false));
            todoRepo.save(new Todo("", false));
            todoRepo.save(new Todo("", false));
        }
    }
}
