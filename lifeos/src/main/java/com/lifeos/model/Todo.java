package com.lifeos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String text;

    @Column(nullable = false)
    private boolean done;

    // ── Constructors ──────────────────────────────────────────────────────────
    public Todo() {}

    public Todo(String text, boolean done) {
        this.text = text;
        this.done = done;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public Long    getId()             { return id; }
    public void    setId(Long id)      { this.id = id; }

    public String  getText()           { return text; }
    public void    setText(String t)   { this.text = t; }

    public boolean isDone()            { return done; }
    public void    setDone(boolean d)  { this.done = d; }
}
