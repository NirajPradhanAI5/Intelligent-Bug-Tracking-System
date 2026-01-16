package com.bugtracker.controller;

import com.bugtracker.model.Bug;
import com.bugtracker.model.Module;
import com.bugtracker.model.Developer;
import com.bugtracker.model.Admin;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * BugController manages CRUD operations for Bug objects with business rules.
 * Business Rules:
 * 1. Modules come automatically from ModuleController
 * 2. Assignees are all developers from DeveloperController
 * 3. Reporter must be an admin from AdminController
 * 4. Severity-based assignment: supporting=low (Junior), core=highest (Lead)
 */
public class BugController {

    private final List<Bug> bugList = new ArrayList<>();
    private final ModuleController moduleController;
    private final DeveloperController developerController;
    private final AdminController adminController;
    private long nextId = 1;

    public BugController() {
        // Initialize dependent controllers
        this.moduleController = new ModuleController();
        this.developerController = new DeveloperController();
        this.adminController = new AdminController();
        
        // Add sample data for demonstration
        createSampleBugs();
    }
    
    /**
     * Constructor with injected dependencies for better testing/flexibility
     */
    public BugController(ModuleController moduleController, 
                        DeveloperController developerController,
                        AdminController adminController) {
        this.moduleController = moduleController;
        this.developerController = developerController;
        this.adminController = adminController;
        
        createSampleBugs();
    }
    
    private void createSampleBugs() {
        // Create sample bugs demonstrating different severity-based assignments
        
        // Core module + HIGH severity = Lead Developer
        Bug bug1 = new Bug("Authentication Failure", "Critical login system down", "Open", "HIGH", "HIGH", "admin1", "Auth", false);
        bug1.setId(nextId++);
        bug1.setAssignee(getSuggestedAssignee("Auth", "HIGH")); // Should assign to Lead
        bug1.setCreatedAt(LocalDateTime.now());
        bug1.setUpdatedAt(LocalDateTime.now());
        bugList.add(bug1);
        
        // Core module + MEDIUM severity = Senior Developer
        Bug bug2 = new Bug("Engine Performance Issue", "Core engine running slower", "Open", "MEDIUM", "MEDIUM", "admin1", "Core Engine", false);
        bug2.setId(nextId++);
        bug2.setAssignee(getSuggestedAssignee("Core Engine", "MEDIUM")); // Should assign to Senior
        bug2.setCreatedAt(LocalDateTime.now());
        bug2.setUpdatedAt(LocalDateTime.now());
        bugList.add(bug2);
        
        // Supporting module = Junior Developer  
        Bug bug3 = new Bug("Documentation Typos", "Several typos in help docs", "Open", "LOW", "LOW", "admin1", "Documentation", false);
        bug3.setId(nextId++);
        bug3.setAssignee(getSuggestedAssignee("Documentation", "LOW")); // Should assign to Junior
        bug3.setCreatedAt(LocalDateTime.now());
        bug3.setUpdatedAt(LocalDateTime.now());
        bugList.add(bug3);
        
        // Medium priority module
        Bug bug4 = new Bug("Report Format Issue", "PDF reports have formatting problems", "In-progress", "MEDIUM", "MEDIUM", "admin1", "Reporting", false);
        bug4.setId(nextId++);
        bug4.setAssignee(getSuggestedAssignee("Reporting", "MEDIUM")); // Should assign to Senior
        bug4.setCreatedAt(LocalDateTime.now().minusDays(2));
        bug4.setUpdatedAt(LocalDateTime.now());
        bugList.add(bug4);
    }

    // === Helper Methods ===
    
    /**
     * Automatically assign severity based on module criticality and current bug load
     * Business Logic:
     * - HIGH criticality modules: HIGH severity if >=3 bugs, MEDIUM if 1-2 bugs, LOW if 0 bugs
     * - MEDIUM criticality modules: MEDIUM severity if >=2 bugs, LOW if <2 bugs  
     * - LOW criticality modules: Always LOW severity
     */
    private String getAutoSeverity(String moduleName) {
        Module module = moduleController.getAllModules().stream()
                .filter(m -> m.getName().equals(moduleName))
                .findFirst()
                .orElse(null);
        
        if (module == null) {
            return "LOW"; // Default for unknown modules
        }
        
        // Count existing bugs for this module
        long bugCount = bugList.stream()
                .filter(bug -> bug.getModuleName().equals(moduleName))
                .count();
        
        switch (module.getCriticalityLevel()) {
            case "HIGH":
                if (bugCount >= 3) return "HIGH";
                if (bugCount >= 1) return "MEDIUM";
                return "LOW";
            case "MEDIUM":
                if (bugCount >= 2) return "MEDIUM";
                return "LOW";
            case "LOW":
            default:
                return "LOW";
        }
    }
    
    /**
     * Automatically assign priority based on module criticality and severity
     * Business Logic:
     * - HIGH severity: Always HIGH priority
     * - MEDIUM severity: HIGH priority for core modules, MEDIUM for others
     * - LOW severity: MEDIUM priority for core modules, LOW for others
     */
    private String getAutoPriority(String moduleName, String severity) {
        Module module = moduleController.getAllModules().stream()
                .filter(m -> m.getName().equals(moduleName))
                .findFirst()
                .orElse(null);
        
        boolean isCoreModule = module != null && "HIGH".equals(module.getCriticalityLevel());
        
        switch (severity) {
            case "HIGH":
                return "HIGH";
            case "MEDIUM":
                return isCoreModule ? "HIGH" : "MEDIUM";
            case "LOW":
            default:
                return isCoreModule ? "MEDIUM" : "LOW";
        }
    }

    /**
     * Get suggested assignee based on module criticality and severity
     * Business Logic:
     * - Core modules (HIGH criticality) + HIGH severity = Lead Developer
     * - Core modules (HIGH criticality) + MEDIUM severity = Senior Developer  
     * - Supporting modules (LOW/MEDIUM criticality) = Junior Developer
     */
    private String getSuggestedAssignee(String moduleName, String severity) {
        Module module = moduleController.getAllModules().stream()
                .filter(m -> m.getName().equals(moduleName))
                .findFirst()
                .orElse(null);
        
        List<Developer> developers = developerController.getAllDevelopers();
        
        if (module != null && "HIGH".equals(module.getCriticalityLevel())) {
            // Core module - assign based on severity
            if ("HIGH".equals(severity)) {
                // Assign to Lead Developer
                return developers.stream()
                        .filter(d -> d.getPosition().toLowerCase().contains("lead"))
                        .findFirst()
                        .map(d -> d.getUsername())
                        .orElse(getAnyDeveloper());
            } else if ("MEDIUM".equals(severity)) {
                // Assign to Senior Developer
                return developers.stream()
                        .filter(d -> d.getPosition().toLowerCase().contains("senior"))
                        .findFirst()
                        .map(d -> d.getUsername())
                        .orElse(getAnyDeveloper());
            }
        }
        
        // Supporting module or LOW severity - assign to Junior Developer
        return developers.stream()
                .filter(d -> d.getPosition().toLowerCase().contains("junior"))
                .findFirst()
                .map(d -> d.getUsername())
                .orElse(getAnyDeveloper());
    }
    
    private String getAnyDeveloper() {
        return developerController.getAllDevelopers().stream()
                .findFirst()
                .map(d -> d.getUsername())
                .orElse("unassigned");
    }
    
    /**
     * Validate that the reporter is an admin
     */
    private boolean isValidReporter(String reporter) {
        return adminController.getAllAdmins().stream()
                .anyMatch(admin -> admin.getUsername().equals(reporter));
    }
    
    /**
     * Validate that the assignee is a developer
     */
    private boolean isValidAssignee(String assignee) {
        if (assignee == null || assignee.trim().isEmpty() || "unassigned".equals(assignee)) {
            return true; // Allow unassigned
        }
        return developerController.getAllDevelopers().stream()
                .anyMatch(dev -> dev.getUsername().equals(assignee));
    }
    
    /**
     * Validate that the module exists
     */
    private boolean isValidModule(String moduleName) {
        return moduleController.getAllModules().stream()
                .anyMatch(module -> module.getName().equals(moduleName));
    }

    // === CRUD Operations ===

    /**
     * Create a new bug with business rule validations
     */
    public boolean createBug(Bug bug) {
        // Validate reporter is admin
        if (!isValidReporter(bug.getReporter())) {
            throw new IllegalArgumentException("Reporter must be a valid admin user");
        }
        
        // Validate module exists
        if (!isValidModule(bug.getModuleName())) {
            throw new IllegalArgumentException("Module does not exist");
        }
        
        // Auto-assign ID
        bug.setId(nextId++);
        
        // Auto-assign severity based on module criticality and load
        String autoSeverity = getAutoSeverity(bug.getModuleName());
        bug.setSeverity(autoSeverity);
        
        // Auto-assign priority based on module and severity
        String autoPriority = getAutoPriority(bug.getModuleName(), autoSeverity);
        bug.setPriority(autoPriority);
        
        // Set timestamps
        bug.setCreatedAt(LocalDateTime.now());
        bug.setUpdatedAt(LocalDateTime.now());
        
        // Auto-assign based on severity if no assignee specified
        if (bug.getAssignee() == null || bug.getAssignee().trim().isEmpty()) {
            bug.setAssignee(getSuggestedAssignee(bug.getModuleName(), autoSeverity));
        } else {
            // Validate specified assignee
            if (!isValidAssignee(bug.getAssignee())) {
                throw new IllegalArgumentException("Assignee must be a valid developer");
            }
        }
        
        // Initialize reopen count
        bug.setReopenCount(0);
        
        bugList.add(bug);
        return true;
    }

    /**
     * Read bug by ID
     */
    public Bug readBugById(long id) {
        return bugList.stream()
                .filter(bug -> bug.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Update existing bug with validations
     */
    public boolean updateBug(Bug updatedBug) {
        Bug existingBug = readBugById(updatedBug.getId());
        if (existingBug == null) {
            return false;
        }
        
        // Validate reporter is admin
        if (!isValidReporter(updatedBug.getReporter())) {
            throw new IllegalArgumentException("Reporter must be a valid admin user");
        }
        
        // Validate module exists
        if (!isValidModule(updatedBug.getModuleName())) {
            throw new IllegalArgumentException("Module does not exist");
        }
        
        // Validate assignee if specified
        if (!isValidAssignee(updatedBug.getAssignee())) {
            throw new IllegalArgumentException("Assignee must be a valid developer");
        }
        
        // Auto-recalculate severity and priority if module changed
        if (!existingBug.getModuleName().equals(updatedBug.getModuleName())) {
            String autoSeverity = getAutoSeverity(updatedBug.getModuleName());
            updatedBug.setSeverity(autoSeverity);
            String autoPriority = getAutoPriority(updatedBug.getModuleName(), autoSeverity);
            updatedBug.setPriority(autoPriority);
        }
        
        // Handle status changes
        if ("Reopened".equals(updatedBug.getStatus()) && !"Reopened".equals(existingBug.getStatus())) {
            updatedBug.setReopenCount(existingBug.getReopenCount() + 1);
        }
        
        // Preserve creation time, update modification time
        updatedBug.setCreatedAt(existingBug.getCreatedAt());
        updatedBug.setUpdatedAt(LocalDateTime.now());
        
        // Replace in list
        for (int i = 0; i < bugList.size(); i++) {
            if (bugList.get(i).getId() == updatedBug.getId()) {
                bugList.set(i, updatedBug);
                return true;
            }
        }
        
        return false;
    }

    /**
     * Delete bug by ID
     */
    public boolean deleteBug(long id) {
        return bugList.removeIf(bug -> bug.getId() == id);
    }

    /**
     * Get all bugs
     */
    public List<Bug> getAllBugs() {
        return new ArrayList<>(bugList);
    }
    
    /**
     * Get bugs by status
     */
    public List<Bug> getBugsByStatus(String status) {
        return bugList.stream()
                .filter(bug -> bug.getStatus().equals(status))
                .collect(Collectors.toList());
    }
    
    /**
     * Get bugs by assignee
     */
    public List<Bug> getBugsByAssignee(String assignee) {
        return bugList.stream()
                .filter(bug -> bug.getAssignee().equals(assignee))
                .collect(Collectors.toList());
    }
    
    /**
     * Get bugs by module
     */
    public List<Bug> getBugsByModule(String moduleName) {
        return bugList.stream()
                .filter(bug -> bug.getModuleName().equals(moduleName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get bugs by severity
     */
    public List<Bug> getBugsBySeverity(String severity) {
        return bugList.stream()
                .filter(bug -> bug.getSeverity().equals(severity))
                .collect(Collectors.toList());
    }

    // === Data Access Methods for UI ===
    
    /**
     * Get all available modules for dropdown
     */
    public List<String> getAvailableModules() {
        return moduleController.getAllModules().stream()
                .map(Module::getName)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all available developers for dropdown
     */
    public List<String> getAvailableDevelopers() {
        return developerController.getAllDevelopers().stream()
                .map(Developer::getUsername)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all available admins for dropdown
     */
    public List<String> getAvailableAdmins() {
        return adminController.getAllAdmins().stream()
                .map(Admin::getUsername)
                .collect(Collectors.toList());
    }
    
    /**
     * Get available statuses
     */
    public List<String> getAvailableStatuses() {
        return List.of("Open", "In-progress", "Fixed", "Closed", "Reopened");
    }
    
    /**
     * Get available severities
     */
    public List<String> getAvailableSeverities() {
        return List.of("LOW", "MEDIUM", "HIGH");
    }
    
    /**
     * Get available priorities
     */
    public List<String> getAvailablePriorities() {
        return List.of("LOW", "MEDIUM", "HIGH");
    }
    
    // === Getters for dependent controllers ===
    
    public ModuleController getModuleController() {
        return moduleController;
    }
    
    public DeveloperController getDeveloperController() {
        return developerController;
    }
    
    public AdminController getAdminController() {
        return adminController;
    }
    
    /**
     * Check if bug exists by ID
     */
    public boolean existsById(long id) {
        return bugList.stream().anyMatch(bug -> bug.getId() == id);
    }
}