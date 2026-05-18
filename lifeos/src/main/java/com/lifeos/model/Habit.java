package com.lifeos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "habits")
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String icon;

    @Column(nullable = false)
    private int target;

    // ── Constructors ──────────────────────────────────────────────────────────
    public Habit() {}

    public Habit(String name, String icon, int target) {
        this.name   = name;
        this.icon   = icon;
        this.target = target;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()             { return id; }
    public void setId(Long id)      { this.id = id; }

    public String getName()         { return name; }
    public void setName(String n)   { this.name = n; }

    public String getIcon()         { return icon; }
    public void setIcon(String i)   { this.icon = i; }

    public int getTarget()          { return target; }
    public void setTarget(int t)    { this.target = t; }
}
