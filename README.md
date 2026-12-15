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

All Java source files are inside the `Codebase` folder. The classes are organized around the campus areas, clusters, and different types of personnel.

### Class Organization

The personnel classes follow this inheritance structure:

```text
Utility (abstract)
├── JanitorialStaff (abstract)
│   ├── Janitor
│   ├── Gardener
│   ├── Grasscutter
│   └── Bagani
├── SkilledWorker (abstract)
│   ├── PPASkilledWorker
│   └── CSOOSkilledWorker
├── Supervisor
└── Driver
```

`Utility` contains the common information and actions shared by all personnel. `JanitorialStaff` and `SkilledWorker` group roles that have similar responsibilities. The other classes define the work performed by each specific role.

### Source Files

| File | Purpose |
|---|---|
| `Main.java` | Entry point of the program. It creates the simulation data and starts the simulator. |
| `Simulator.java` | Displays the menus and handles the user's choices, including checking data, supervisor actions, employee actions, and attendance. |
| `SimulationData.java` | Sets up the sample campus areas, clusters, personnel, relievers, and supervisors. |
| `Area.java` | Represents a campus area and keeps track of its personnel count, required personnel, building or ground type, floor, and busy status. |
| `Cluster.java` | Groups areas under one cluster, keeps its assigned supervisor, and checks for understaffed areas. |
| `Utility.java` | Abstract parent class for all personnel. Holds shared details such as ID, name, assigned area, employment status, shift, and attendance status. |
| `JanitorialStaff.java` | Abstract class for personnel assigned to janitorial and grounds-related work. |
| `Janitor.java` | Represents janitors who maintain indoor areas. Irregular janitors can also serve as relievers. |
| `Gardener.java` | Represents personnel who maintain plants and landscaped grounds. |
| `Grasscutter.java` | Represents personnel who maintain grass and open grounds. |
| `Bagani.java` | Represents personnel who handle heavy-load transfers around the campus. |
| `SkilledWorker.java` | Abstract class for skilled workers and their assigned office. |
| `PPASkilledWorker.java` | Represents skilled workers under the Physical Plant Administration (PPA). |
| `CSOOSkilledWorker.java` | Represents skilled workers under the Campus Services and Operations Office (CSOO). |
| `Supervisor.java` | Represents personnel assigned to oversee a cluster, check staffing coverage, request relievers, and approve overtime. |
| `Driver.java` | Represents drivers who transport passengers along assigned routes. |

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


## Documentation

For a more detailed explanation of the Velocity Care project, including its background, objectives, system design, and implementation, you may refer to the accompanying thesis paper.

- **LaTex Document: ** You can find the PDF version inside the `LaTex Document` folder of this repository.
- **Overleaf Project: ** View the paper on Overleaf. [Here] (https://www.overleaf.com/project/6b1fc0c7181e8738baba3006/share#78ea1ddf1f023d4680de41d96e22c69c506a70d48f77d667)
