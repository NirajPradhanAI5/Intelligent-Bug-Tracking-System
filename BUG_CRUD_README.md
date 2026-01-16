# Bug CRUD System - Documentation

## Overview
This Bug CRUD system provides comprehensive Create, Read, Update, and Delete operations for bug management with **automatic severity and priority assignment** based on module criticality and load, plus intelligent assignee selection.

## Key Features

### Business Rules Implemented

1. **Automatic Module Population**: All available modules are loaded from the ModuleController automatically
2. **Admin Reporter Validation**: Only admin users can create/report bugs
3. **Developer Assignee Management**: All developers are available for assignment
4. **Automatic Severity Assignment**: Based on module criticality and current bug count:
   - **Core Modules (HIGH criticality)**:
     - 0 bugs: LOW severity
     - 1-2 bugs: MEDIUM severity  
     - 3+ bugs: HIGH severity
   - **Medium Modules (MEDIUM criticality)**:
     - 0-1 bugs: LOW severity
     - 2+ bugs: MEDIUM severity
   - **Supporting Modules (LOW criticality)**:
     - Always: LOW severity
5. **Automatic Priority Assignment**: Based on module criticality and assigned severity:
   - **HIGH severity**: Always HIGH priority
   - **MEDIUM severity**: HIGH priority for core modules, MEDIUM for others
   - **LOW severity**: MEDIUM priority for core modules, LOW for others
6. **Severity-Based Assignee Selection**: Automatic assignee based on calculated severity:
   - **HIGH severity** → Lead Developer (dev3)
   - **MEDIUM severity** → Senior Developer (dev2) 
   - **LOW severity** → Junior Developer (dev1)

### CRUD Operations

#### Create Bug
- **Required Fields**: Title, Reporter (must be admin), Module (must exist)
- **Optional Fields**: Description, Assignee
- **Auto-Generated**: ID, Creation timestamp, **Severity, Priority**, Assignee (if not specified)
- **Validation**: Reporter must be admin, Module must exist, Assignee must be developer (if specified)

#### Read Bug
- Search by ID to retrieve complete bug information
- Displays all bug details in the form
- Shows auto-calculated severity and priority in success message

#### Update Bug
- Modify existing bugs with full validation
- **Auto-recalculates severity and priority if module changes**
- Handles status changes (tracks reopen count)
- Validates all business rules
- Updates modification timestamp

#### Delete Bug
- Remove bugs by ID with confirmation
- Permanent deletion from system

## Technical Architecture

### Controllers
- **BugController**: Main CRUD operations with automatic assignment logic
- **ModuleController**: Module management (Auth, Reporting, Core Engine, Documentation, UI Components)
- **DeveloperController**: Developer management with position hierarchy
- **AdminController**: Admin user management

### Models
- **Bug**: Core entity with all bug properties
- **Module**: Project modules with criticality levels
- **Developer**: Extends Admin with position information
- **Admin**: Base user entity

### Views
- **BugView**: Complete Swing UI for bug management
- Features table view, form-based editing, dropdown selections
- **No input fields for severity/priority** - automatically calculated and displayed

## Automatic Assignment Logic

### Severity Calculation
```
For HIGH criticality modules (Auth, Core Engine):
- Bug count 0: LOW severity
- Bug count 1-2: MEDIUM severity  
- Bug count 3+: HIGH severity

For MEDIUM criticality modules (Reporting, UI Components):
- Bug count 0-1: LOW severity
- Bug count 2+: MEDIUM severity

For LOW criticality modules (Documentation):
- Always: LOW severity
```

### Priority Calculation
```
HIGH severity → HIGH priority (always)
MEDIUM severity → HIGH priority (core modules) / MEDIUM priority (others)
LOW severity → MEDIUM priority (core modules) / LOW priority (others)
```

### Assignee Selection
```
HIGH severity → Lead Developer (dev3)
MEDIUM severity → Senior Developer (dev2)
LOW severity → Junior Developer (dev1)
```

## Sample Data

### Modules
1. **Auth** (HIGH criticality) - Authentication system
2. **Core Engine** (HIGH criticality) - Core business logic
3. **Reporting** (MEDIUM criticality) - Report generation
4. **Documentation** (LOW criticality) - Help system
5. **UI Components** (MEDIUM criticality) - Frontend components

### Developers
1. **dev1** (Junior Developer) - Handles LOW severity issues
2. **dev2** (Senior Developer) - Handles MEDIUM severity issues
3. **dev3** (Lead Developer) - Handles HIGH severity issues

### Sample Bugs
The system comes pre-populated with 4 sample bugs demonstrating different assignment scenarios.

## How to Use

### Using the UI (BugView)
1. **Create**: Fill form fields and click "Create"
   - System automatically calculates severity and priority
   - Auto-assigns appropriate developer based on calculated severity
   - Shows calculated values in success message
   
2. **Read**: Enter Bug ID and click "Read"
   - Populates form with bug details
   - Shows auto-calculated severity and priority in message
   - Can also click on table rows to select
   
3. **Update**: Modify form fields and click "Update"
   - Requires valid Bug ID
   - Recalculates severity/priority if module changed
   - Shows updated values in success message
   
4. **Delete**: Enter Bug ID and click "Delete"
   - Confirms before deletion
   - Removes from system permanently

### Programmatic Usage
```java
BugController controller = new BugController();

// Create a new bug (severity and priority auto-calculated)
Bug bug = new Bug("Title", "Description", "Open", "", "", "admin1", "Auth", false);
controller.createBug(bug); 
// Auto-calculates severity based on Auth module load
// Auto-calculates priority based on severity and module criticality
// Auto-assigns appropriate developer based on calculated severity

// Read bug
Bug retrievedBug = controller.readBugById(1);

// Update bug (recalculates if module changes)
bug.setModuleName("Core Engine");
controller.updateBug(bug); // Severity/priority recalculated for new module

// Delete bug
controller.deleteBug(1);
```

## Validation Rules

1. **Reporter Validation**: Must be a valid admin username
2. **Module Validation**: Must be an existing module name
3. **Assignee Validation**: Must be a valid developer username (or empty)
4. **Required Fields**: Title, Reporter, and Module are mandatory
5. **Automatic Fields**: Severity and Priority cannot be manually set

## Testing

Run the included test class to verify all functionality:
```bash
javac -cp src -d build/classes src/com/bugtracker/test/BugCRUDTest.java src/com/bugtracker/model/*.java src/com/bugtracker/controller/*.java
java -cp build/classes com.bugtracker.test.BugCRUDTest
```

The test demonstrates:
- All CRUD operations
- **Automatic severity/priority assignment based on module load**
- Severity-based assignee selection logic
- Business rule validations
- Error handling

## Test Results Example

```
Auth Module (0 existing bugs) -> Severity: MEDIUM, Priority: HIGH
Auth Module (1 existing bug) -> Severity: MEDIUM, Priority: HIGH  
Auth Module (2 existing bugs) -> Severity: HIGH, Priority: HIGH
Auth Module (3+ existing bugs) -> Severity: HIGH, Priority: HIGH

Documentation Module (LOW criticality) -> Severity: LOW, Priority: LOW
Reporting Module (0 existing bugs) -> Severity: LOW, Priority: LOW
Reporting Module (2+ existing bugs) -> Severity: MEDIUM, Priority: MEDIUM

HIGH severity Auth bug -> Assignee: dev3 (Lead)
MEDIUM severity Auth bug -> Assignee: dev2 (Senior)  
LOW severity Doc bug -> Assignee: dev1 (Junior)
```

## Error Handling

The system provides comprehensive error handling:
- Invalid inputs show user-friendly error messages
- Business rule violations are clearly explained
- UI provides confirmation dialogs for destructive operations
- All operations are validated before execution
- **Severity/priority automatically calculated** - no manual input errors

## Future Enhancements

Potential improvements could include:
- Database persistence
- More sophisticated load-balancing algorithms
- User authentication and authorization
- Advanced search and filtering
- Email notifications for assignments
- Bug workflow management
- Time tracking and SLA management
- Dynamic severity escalation based on age