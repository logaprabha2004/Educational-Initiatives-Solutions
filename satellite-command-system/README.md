# Satellite Command System

This is a Java console application simulating a Satellite Command System. It demonstrates command pattern, SOLID principles, robust exception handling, and modular design.

## Features

- Rotate satellite orientation (North, South, East, West)
- Activate and deactivate solar panels
- Collect data only when solar panels are active
- Command-driven console input interface
- Custom exceptions and centralized logging with timestamps
- Command parser with input validation and help support

## Prerequisites

- Java JDK 8 or above
- Build tool like `javac` or use any Java IDE (Eclipse, IntelliJ, NetBeans)

## Project Structure

Source files are organized under `com.company.satellite` packages separating core logic, commands, exceptions, and logging.

## How to Build and Run

1. Compile all `.java` files:

2. Run the compiled program from the output directory:


3. Use commands in the prompt:

- `rotate North` (or South, East, West)
- `activatePanels`
- `deactivatePanels`
- `collectData`
- `help` to list available commands
- `exit` to quit the application


## Notes

- Data cannot be collected unless solar panels are active
- Invalid commands or arguments provide error feedback without terminating the application
- Logging messages appear with timestamps showing system activity

## Extensibility

This project is designed with extensibility in mind — adding commands or enhancing logic involves minimal disruption due to use of the Command Design Pattern and SOLID principles.