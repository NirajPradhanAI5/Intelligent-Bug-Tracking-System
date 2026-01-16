/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bugtracker.model;

import java.time.LocalDateTime;
/**
 * The Admin class represents an administrative user of the
 * Intelligent Bug Tracking System.
 * <p>
 * An admin account is used to manage users, view and update bug records,
 * configure rule-based severity behaviour, and generally perform higher-level
 * maintenance tasks that normal users cannot perform.
 * This model stores login credentials, profile information,
 * and basic access-control flags for the admin.
 */
public class Admin {

    private long id;                 // unique admin ID
    private String username;        // login username
    private String passwordHash;    // hashed password (never plain text)
    private String fullName;        // admin's full name
    private String email;           // contact email
    private String phoneNumber;     // optional phone
    private String role;            // e.g., "ADMIN", "SUPER_ADMIN"
    private boolean active;         // can this account log in?
    private boolean locked;         // locked after too many failed attempts
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;

    public Admin() {
    }

    public Admin(long id,
                 String username,
                 String passwordHash,
                 String fullName,
                 String email,
                 String phoneNumber,
                 String role,
                 boolean active,
                 boolean locked,
                 LocalDateTime createdAt,
                 LocalDateTime lastLoginAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.active = active;
        this.locked = locked;
        this.createdAt = createdAt;
        this.lastLoginAt = lastLoginAt;
    }

    // Getters and setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(LocalDateTime lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }
}
