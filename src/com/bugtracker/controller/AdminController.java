/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bugtracker.controller;
import com.bugtracker.model.Admin;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * AdminController manages CRUD operations for Admin objects.
 */
public class AdminController {

    private final List<Admin> adminList = new ArrayList<>();

    public AdminController() {
        // sample data
        adminList.add(new Admin(1, "admin1", "admin1", "Admin One",
                "admin1@example.com", "9800000001", "ADMIN", true, false,
                LocalDateTime.now(), null));
    }

    public boolean createAdmin(Admin admin) {
        for (Admin a : adminList) {
            if (a.getId() == admin.getId()) {
                return false;  // duplicate ID
            }
        }

        // check duplicate username
        for (Admin a : adminList) {
            if (a.getUsername().equalsIgnoreCase(admin.getUsername())) {
                return false;  // duplicate username
            }
        }

        adminList.add(admin);
        return true;
    }

    public Admin readAdminById(long id) {
        for (Admin a : adminList) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public boolean updateAdmin(Admin updated) {
        for (int i = 0; i < adminList.size(); i++) {
            if (adminList.get(i).getId() == updated.getId()) {
                adminList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAdmin(long id) {
        return adminList.removeIf(a -> a.getId() == id);
    }
    
    public List<Admin> getAllAdmins() {
        return new ArrayList<>(adminList);
    }
}
