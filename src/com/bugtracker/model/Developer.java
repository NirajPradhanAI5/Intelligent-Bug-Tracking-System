/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bugtracker.model;

/**
 * The Developer class represents a developer user in the
 * Intelligent Bug Tracking System who also has admin-level
 * credentials and permissions inherited from Admin.
 * <p>
 * In addition to the standard admin properties (username, password hash,
 * role, active/locked flags, etc.), a developer has a position in the team
 * and an area of technical specialty, which can be used for assigning bugs
 * to the most suitable person.
 */
public class Developer extends Admin {

    /**
     * Position or title of the developer within the organisation,
     * e.g. "Junior Developer", "Senior Developer", "Team Lead".
     */
    private String position;



    /**
     * Default constructor required for frameworks and manual instantiation.
     */
    public Developer() {
        super();
    }

    /**
     * Constructor that initializes only developer-specific fields.
     * Other admin-related fields can be set later via setters.
     *
     * @param position  Developer's position/title in the team
     * @param specialty Developer's main technical specialty
     */
    public Developer(String position, String specialty) {
        super();
        this.position = position;
    }

    /**
     * Full constructor which calls the parent Admin constructor to set
     * common admin fields and then sets developer-specific fields.
     * @param active
     * @param username
     * @param passwordHash
     * @param fullName
     * @param email
     * @param phoneNumber
     * @param role
     * @param locked
     * @param createdAt
     * @param lastLoginAt
     * @param position
     */
    public Developer(long id,
                     String username,
                     String passwordHash,
                     String fullName,
                     String email,
                     String phoneNumber,
                     String role,
                     boolean active,
                     boolean locked,
                     java.time.LocalDateTime createdAt,
                     java.time.LocalDateTime lastLoginAt,
                     String position) {
        super(id, username, passwordHash, fullName, email, phoneNumber,
              role, active, locked, createdAt, lastLoginAt);
        this.position = position;
    }

    /** Returns the position/title of the developer.
     * @return  */
    public String getPosition() {
        return position;
    }

    /** Sets the position/title of the developer.
     * @param position */
    public void setPosition(String position) {
        this.position = position;
    }
}
