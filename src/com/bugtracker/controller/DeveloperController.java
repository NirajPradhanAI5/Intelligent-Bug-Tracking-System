package com.bugtracker.controller;

import com.bugtracker.model.Developer;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DeveloperController manages CRUD operations for Developer objects.
 */
public class DeveloperController {

    private final List<Developer> developerList = new ArrayList<>();

    public DeveloperController() {
        // sample developers with different positions for severity-based assignment
        developerList.add(new Developer(
                101, "dev1", "dev1", "Dev One",
                "dev1@example.com", "9800001001", "DEVELOPER",
                true, false, LocalDateTime.now(), null,
                "Junior Developer"));

        developerList.add(new Developer(
                102, "dev2", "dev2", "Dev Two",
                "dev2@example.com", "9800001002", "DEVELOPER",
                true, false, LocalDateTime.now(), null,
                "Senior Developer"));
                
        developerList.add(new Developer(
                103, "dev3", "dev3", "Dev Three",
                "dev3@example.com", "9800001003", "DEVELOPER",
                true, false, LocalDateTime.now(), null,
                "Lead Developer"));
    }

    // --- duplicate helpers ---

    public boolean existsById(long id) {
        return developerList.stream().anyMatch(d -> d.getId() == id);
    }

    public boolean existsByUsername(String username) {
        return developerList.stream()
                .anyMatch(d -> d.getUsername().equalsIgnoreCase(username));
    }

    // --- CRUD methods ---

    /** Create new developer if ID and username are unique. */
    public boolean createDeveloper(Developer dev) {
        if (existsById(dev.getId()) || existsByUsername(dev.getUsername())) {
            return false; // duplicate found
        }
        developerList.add(dev);
        return true;
    }

    public Developer readDeveloperById(long id) {
        for (Developer d : developerList) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public boolean updateDeveloper(Developer updated) {
        for (int i = 0; i < developerList.size(); i++) {
            if (developerList.get(i).getId() == updated.getId()) {
                developerList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteDeveloper(long id) {
        return developerList.removeIf(d -> d.getId() == id);
    }

    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerList);
    }
}
