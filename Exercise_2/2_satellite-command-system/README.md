Satellite Command System

A robust Java console application that simulates controlling a satellite in orbit. Implements the Command design pattern, adheres to SOLID principles, handles errors gracefully, and follows professional modular structure. Designed for scalability, maintainability, and demonstration of OOP best practices.

Features

- **Command-Driven CLI:** Issue commands to control the satellite from the console.
- **State Management:** Persist and display current satellite orientation, solar panel status, and data collected.
- **Command Pattern:** Extensible encapsulation for each command.
- **SOLID Principles:** Strict use of OOP and clean separation of concerns.
- **Logging:** Centralized logger for timestamped info, warning, and error events.
- **Robust Exception Handling:** Custom exceptions for invalid commands, illegal state, and system errors.
- **Input Validation:** Friendly error messages and protection against bad input.

Satellite Functional Requirements

- **Rotate:** Change satellite orientation.  
  Usage: `rotate North|South|East|West`
- **Activate Panels:** Extend/activate solar panels.  
  Usage: `activatePanels`
- **Deactivate Panels:** Fold back/deactivate solar panels.  
  Usage: `deactivatePanels`
- **Collect Data:** Collect 10 data units (requires active solar panels).  
  Usage: `collectData`
- **Help:** Display usage and command list.  
  Usage: `help`
- **Exit:** Shut down the console app.  
  Usage: `exit`

Getting Started

1. Prerequisites

- Java JDK 8 or higher
- A terminal or command prompt

2. Project Structure

satellite-command-system/
├── src/
│   └── Main.java
│   └── com/
│       └── company/
│           └── satellite/
│               ├── core/
│               ├── commands/
│               ├── exceptions/
│               └── logger/

Compiling

From your project root directory, run:

javac -d out src/Main.java src/com/company/satellite/core/*.java src/com/company/satellite/commands/*.java src/com/company/satellite/exceptions/*.java src/com/company/satellite/logger/*.java

(If your system/terminal shell supports it, you can also run `javac -d out src/**/*.java` to compile recursively)

Running

From your project root directory, run:

java -cp out Main

If your `Main.java` file is inside a package, use its full qualified name, for example:

java -cp out com.company.satellite.Main

Usage Example

Sample console session:

$ help
$ rotate South
$ activatePanels
$ collectData
$ deactivatePanels
$ collectData        (will show an error because panels are now inactive)
$ exit


Each command prints updated satellite status and logs the action.

Extending the System

- **Add New Commands:** Implement a new Command class in `commands/` and update `CommandParser`.
- **State Persistence:** Add file read/write methods in `SatelliteState`.
- **Batch/Scripted Commands:** Enhance Main to accept a file path and process commands from a file.
- **Role-based Access:** Restrict available commands depending on user/operator role.

Authors

- Logaprabha S P

**Note:** If you encounter permission or file path errors, ensure your terminal is opened at the project root and file structure matches the description above.


Satellite Command System

A modular Java console-based simulation for managing a satellite's orientation, solar panels, and data collection. Designed using SOLID principles, the Command design pattern, and robust exception handling for professional and scalable development.

Features

- **Rotate Satellite:** Set the orientation (North, South, East, West).
- **Solar Panel Control:** Activate/deactivate solar panels.
- **Data Collection:** Collect data only if panels are active, with validation and feedback.
- **CLI Command Interface:** Interactive prompt with help and error messages.
- **Centralized Logging:** Timestamped activity and error logs.
- **Extensible Codebase:** Add new commands by creating a command class.
- **Robust Error Handling:** Friendly messages for invalid commands and illegal actions.

Usage

 Building

Compile from project root:

bash (Cmd)

javac -d out src/Main.java src/com/company/satellite/core/*.java src/com/company/satellite/commands/*.java src/com/company/satellite/exceptions/*.java src/com/company/satellite/logger/*.java

Running

command:java -cp out Main

(*If Main.java has a package, use the full class name.*)

 Example Commands

$ rotate South
$ activatePanels
$ collectData
$ deactivatePanels
$ help
$ exit

Command Reference

- `rotate <North|South|East|West>` — Changes orientation.
- `activatePanels` — Activates solar panels.
- `deactivatePanels` — Deactivates solar panels.
- `collectData` — Increases collected data by 10 if panels are active.
- `help` — Lists available commands.
- `exit` — Exits the program.

