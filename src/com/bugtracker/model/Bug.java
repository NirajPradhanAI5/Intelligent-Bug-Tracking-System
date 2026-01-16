/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bugtracker.model;

import java.time.LocalDateTime;

/**
 * The Bug class represents a single defect/issue in the
 * Intelligent Bug Tracking System.
 * <p>
 * Each bug record stores identification, descriptive information,
 * severity and priority levels, life-cycle status, ownership (reporter
 * and assignee), module information, and audit timestamps. This model
 * is the core entity used for tracking, searching, sorting, and applying
 * rule-based severity escalation (time-based, reopen-based, and module
 * criticality rules).
 */
public class Bug {


    private long id;
    private String title;
    private String description;
    private String status;
    private String severity;
    private String priority;
    private String reporter;
    private String assignee;
    private String moduleName;
    private int reopenCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime dueDate;
    
    public Bug() {
    }

    /**
     * Convenience constructor for required fields when creating a new bug.
     * @param title
     * @param description
     * @param status
     * @param severity
     * @param priority
     * @param coreModule
     * @param reporter
     * @param moduleName
     */
    public Bug(String title,
               String description,
               String status,
               String severity,
               String priority,
               String reporter,
               String moduleName,
               boolean coreModule) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.severity = severity;
        this.priority = priority;
        this.reporter = reporter;
        this.moduleName = moduleName;
        this.reopenCount = 0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // --- Getters and setters ---

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
        this.updatedAt = LocalDateTime.now();
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
        this.updatedAt = LocalDateTime.now();
    }

    public String getReporter() {
        return reporter;
    }

    public void setReporter(String reporter) {
        this.reporter = reporter;
        this.updatedAt = LocalDateTime.now();
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
        this.updatedAt = LocalDateTime.now();
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
        this.updatedAt = LocalDateTime.now();
    }


    public int getReopenCount() {
        return reopenCount;
    }

    public void setReopenCount(int reopenCount) {
        this.reopenCount = reopenCount;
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

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
        this.updatedAt = LocalDateTime.now();
    }
}
