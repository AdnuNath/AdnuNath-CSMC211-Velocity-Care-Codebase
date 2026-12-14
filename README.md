# Velocity Care

Velocity Care is a Java-based, console application that simulates how campus utility personnel are assigned and managed across different areas of a campus.

The project focuses on keeping track of staff assignments, checking whether areas have enough personnel, and helping supervisors respond when an area is understaffed. It also includes simple actions for employees, supervisors, and attendance.

## Features

- **View campus information** – Check clusters, buildings, supervisors, and staff assignments.
- **Check staff coverage** – See how many personnel are assigned to each area and whether the area is understaffed.
- **Manage relief assignments** – Allow supervisors to assign available relievers to areas that need additional staff.
- **Approve overtime** – Let supervisors mark an area as busy when overtime is approved.
- **Record attendance** – Mark an employee as absent or present and update the personnel count of their assigned area.
- **Simulate employee work** – Choose an employee and run the work action for their role.
- **View staff by category** – Group personnel by employment status, assigned area, or shift.

## Staff and Campus Setup

The program starts with sample data already provided in `SimulationData.java`. It includes:

- 4 campus clusters
- 20 campus areas
- 88 personnel records
- Different roles, including janitors, gardeners, grasscutters, Bagani, drivers, skilled workers, relievers, and supervisors

The names, assignments, and counts are sample data used for the simulation. They can be changed in `SimulationData.java`.

## Technologies Used

- **Java** – Main programming language
- **Java Collections Framework** – Used to organize areas, clusters, personnel, and relievers

## Project Structure

All Java source files are inside the `Codebase` folder.

| File | Purpose |
|---|---|
| `Main.java` | Starts the program and creates the simulation data. |
| `Simulator.java` | Displays the console menu and handles user choices. |
| `SimulationData.java` | Creates the sample campus areas, clusters, personnel, and supervisors. |
| `Area.java` | Represents a campus area and tracks its personnel count and staffing requirement. |
| `Cluster.java` | Groups campus areas and checks which areas are understaffed. |
| `Utility.java` | Base class for personnel, with shared details and actions. |
| `JanitorialStaff.java` | Base class for janitorial roles. |
| `Janitor.java` | Represents janitors and reliever janitors. |
| `Gardener.java` | Represents gardening personnel. |
| `Grasscutter.java` | Represents grass-cutting personnel. |
| `Bagani.java` | Represents Bagani personnel. |
| `Driver.java` | Represents drivers and their transport routes. |
| `SkilledWorker.java` | Base class for skilled workers. |
| `CSOOSkilledWorker.java` | Represents CSOO skilled workers. |
| `PPASkilledWorker.java` | Represents PPA skilled workers. |
| `Supervisor.java` | Handles cluster coverage checks, relief requests, and overtime approval. |

## How to Run

You need **Java Development Kit (JDK) 9 or later** installed on your computer.

1. Download or clone this repository.
2. Open a terminal or command prompt.
3. Go to the `Codebase` folder:

   ```bash
   cd Codebase
   ```

4. Compile the Java files:

   ```bash
   javac *.java
   ```

5. Run the program:

   ```bash
   java Main
   ```

The main menu will appear in the terminal. Enter the number of the action you want to use.

## Notes

- This is a console-based simulation, not a web or desktop application.
- The program uses predefined sample data from `SimulationData.java`.
- Changes made while the program is running are kept in memory only. They are not saved to a database or file, so the original sample data is loaded again when the program is restarted.

## About the Project

Velocity Care was developed as an academic project for **CSMC211**. It demonstrates object-oriented programming concepts in Java through a practical simulation of campus utility personnel management.
