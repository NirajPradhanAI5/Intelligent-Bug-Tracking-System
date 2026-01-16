/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bugtracker.model;

import java.time.LocalDateTime;

/**
 * The Module class represents a functional component or subsystem
 * within the software application (for example, "Authentication",
 * "Reporting", or "Core Engine").
 * <p>
 * Each module has a name, description, ownership information, and
 * a criticality flag indicating whether it is a core module. This
 * model is used to link bugs to specific modules and to drive
 * rule-based severity escalation (core modules cannot have LOW severity).
 */
public class Module {

    /** Unique identifier for the module (typically from the database). */
    private long id;

    /** Short, unique name of the module, e.g. "Auth", "Inventory", "CoreEngine". */
    private String name;

    /** Longer description explaining the purpose and responsibilities of the module. */
    private String description;

    /**
     * Logical owner or responsible team for this module,
     * e.g. "Backend Team", "Payments Squad".
     */
    private String owner;


    /** Optional: business/technical criticality level, e.g. "LOW", "MEDIUM", "HIGH". */
    private String criticalityLevel;

    /** Date and time when this module entry was created. */
    private LocalDateTime createdAt;

    /** Date and time when this module entry was last updated. */
    private LocalDateTime updatedAt;

    /** Default no-argument constructor. */
    public Module() {
    }

    /** Convenience constructor for quickly creating a module. */
    public Module(String name,
                  String description,
                  String owner,
                  String criticalityLevel) {
        this.name = name;
        this.description = description;
        this.owner = owner;
        this.criticalityLevel = criticalityLevel;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // --- Getters and setters ---

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
        this.updatedAt = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
        this.updatedAt = LocalDateTime.now();
    }


    public String getCriticalityLevel() {
        return criticalityLevel;
    }

    public void setCriticalityLevel(String criticalityLevel) {
        this.criticalityLevel = criticalityLevel;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
