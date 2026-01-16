package com.bugtracker.controller;

import com.bugtracker.model.Module;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * ModuleController manages CRUD operations for Module objects.
 */
public class ModuleController {

    private final List<Module> moduleList = new ArrayList<>();

    public ModuleController() {
        // sample modules with different criticality levels
        Module m1 = new Module("Auth", "User login and registration",
                "Backend Team", "HIGH");
        m1.setId(1);
        m1.setCreatedAt(LocalDateTime.now());
        moduleList.add(m1);

        Module m2 = new Module("Reporting", "Generate PDF/Excel reports",
                "Reporting Team", "MEDIUM");
        m2.setId(2);
        m2.setCreatedAt(LocalDateTime.now());
        moduleList.add(m2);
        
        Module m3 = new Module("Core Engine", "Core business logic processing",
                "Core Team", "HIGH");
        m3.setId(3);
        m3.setCreatedAt(LocalDateTime.now());
        moduleList.add(m3);
        
        Module m4 = new Module("Documentation", "Help and documentation system",
                "Support Team", "LOW");
        m4.setId(4);
        m4.setCreatedAt(LocalDateTime.now());
        moduleList.add(m4);
        
        Module m5 = new Module("UI Components", "Reusable UI components",
                "Frontend Team", "MEDIUM");
        m5.setId(5);
        m5.setCreatedAt(LocalDateTime.now());
        moduleList.add(m5);
    }

    // duplicate checks
    public boolean existsById(long id) {
        return moduleList.stream().anyMatch(m -> m.getId() == id);
    }

    public boolean existsByName(String name) {
        return moduleList.stream()
                .anyMatch(m -> m.getName().equalsIgnoreCase(name));
    }

    // CRUD

    /** Create module if ID and name are unique. */
    public boolean createModule(Module module) {
        if (existsById(module.getId()) || existsByName(module.getName())) {
            return false;
        }
        module.setCreatedAt(LocalDateTime.now());
        module.setUpdatedAt(LocalDateTime.now());
        moduleList.add(module);
        return true;
    }

    public Module readModuleById(long id) {
        for (Module m : moduleList) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public boolean updateModule(Module updated) {
        for (int i = 0; i < moduleList.size(); i++) {
            if (moduleList.get(i).getId() == updated.getId()) {
                updated.setUpdatedAt(LocalDateTime.now());
                moduleList.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteModule(long id) {
        return moduleList.removeIf(m -> m.getId() == id);
    }

    public List<Module> getAllModules() {
        return new ArrayList<>(moduleList);
    }
}
