package com.bugtracker.controller;

import com.bugtracker.model.Admin;
import java.util.ArrayList;
import java.util.List;

/**
 * LoginController is responsible for authenticating users (Admins)
 * using an in-memory list of Admin objects.
 */
public class LoginController {

    private final List<Admin> adminList = new ArrayList<>();

    public LoginController() {
        // preload at least 5 admin accounts
        adminList.add(new Admin(1, "admin1", "pass1hash", "Admin One",
                "admin1@example.com", "9800000001", "ADMIN", true, false,
                null, null));
        adminList.add(new Admin(2, "admin2", "pass2hash", "Admin Two",
                "admin2@example.com", "9800000002", "ADMIN", true, false,
                null, null));
        adminList.add(new Admin(3, "lead1", "leadhash", "Lead Admin",
                "lead1@example.com", "9800000003", "SUPER_ADMIN", true, false,
                null, null));
        adminList.add(new Admin(4, "devadmin", "devhash", "Dev Admin",
                "devadmin@example.com", "9800000004", "ADMIN", true, false,
                null, null));
        adminList.add(new Admin(5, "support", "supporthash", "Support Admin",
                "support@example.com", "9800000005", "ADMIN", true, false,
                null, null));
    }

    /**
     * Checks the given username and password (plain for now) against the list.
     * Returns true if a matching active, not-locked admin is found.
     */
    public boolean authenticate(String username, String password) {

        for (Admin admin : adminList) {
            
            if (admin.isActive() && !admin.isLocked()
                    && admin.getUsername().equals(username)
                    && admin.getPasswordHash().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
