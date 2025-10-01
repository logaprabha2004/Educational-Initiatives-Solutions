Rocket Launch Simulator (Professional Version)

 Overview
This is a terminal-based Rocket Launch Simulator that models the process of launching a rocket to place a satellite into orbit. It simulates rocket stages, fuel consumption, altitude, and speed in discrete time steps, providing real-time telemetry updates to the user.

The project demonstrates the use of key design patterns including Singleton, Command, and Observer patterns, and adheres to SOLID principles for maintainability and scalability.

 Features
- Singleton pattern ensures a single instance of Mission Control managing the rocket.
- Command pattern encapsulates launch commands (`start_checks`, `launch`, `fast_forward`) for easy future extension.
- Observer pattern provides real-time telemetry and mission updates.
- Simulation of rocket stages with automatic separation at set altitudes (50 km).
- Mission success upon reaching orbit altitude (100 km).
- Mission failure handling due to fuel exhaustion.
- Proper logging and error handling throughout the flow.
- Modular and extensible architecture.

 Project Structure
RocketLaunchSimulator/
├── src/
│ ├── patterns/ # Design patterns (Singleton, Command, Observer)
│ ├── models/ # Rocket state and simulation logic
│ ├── ui/ # Console UI for user input and command execution
│ └── Main.java # Application entry point
├── README.md # This documentation file
├── .gitignore # Ignored files in version control

text

 Running the Simulator

 Prerequisites
- Java JDK 8 or above installed
- `javac` and `java` commands accessible in terminal/command prompt

 Compile the code
From the root directory, run:
javac src/**/*.java

text

 Run the program
Execute the simulator with:
java -cp src Main

text

 Usage and Commands

| Command           | Description                                      |
|-------------------|------------------------------------------------|
| `start_checks`    | Run pre-launch system checks (must run first). |
| `launch`          | Begin the launch sequence after checks complete.|
| `fast_forward X`  | Advance simulation by X seconds (X = positive integer).|
| `exit`            | Exit the simulator.                             |

### Example Interaction
start_checks
[TELEMETRY] All systems are 'Go' for launch.

launch
[TELEMETRY] Launch initiated! Stage: Stage 1
[TELEMETRY] Stage: Stage 1, Fuel: 98%, Altitude: 10 km, Speed: 100 km/h
...

fast_forward 20
[TELEMETRY] Stage: Stage 1, Fuel: 58%, Altitude: 50 km, Speed: 600 km/h
[TELEMETRY] Stage 1 complete. Separating stage. Entering Stage 2.
...

text

 Error Handling
- Invalid commands are notified to the user.
- Commands executed in inappropriate states (e.g., launching without checks) will notify errors.
- Invalid fast forward inputs are handled gracefully.

 Extensibility Ideas
- Add abort, emergency shutdown commands.
- Simulate random events (engine failure, weather).
- Persist telemetry logs to file or database.
- Create a GUI front end for more interactive visualization.

 Author
Loga Prabha S P  