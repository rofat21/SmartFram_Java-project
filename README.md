# 🐄 Smart Farm Management System

A Java Swing desktop app to manage farm animals (Cow, Chicken, Goat), track daily production and feed cost, and calculate **profit / loss**.

Built with the **4 OOP pillars** and **ArrayList** only (no database, no external library).

## Features

- Add, Update, Delete, Search animals
- Filter by animal type
- Auto calculation of daily income, feed cost and profit / loss
- Dashboard with total animals, income, cost and net profit

## OOP Concepts

| Pillar | Usage |
|---|---|
| Abstraction | `Animal` abstract class |
| Inheritance | `Cow`, `Chicken`, `Goat` extend `Animal` |
| Encapsulation | Private fields with getters / setters |
| Polymorphism | `calculateDailyIncome()` overridden in each class |

Data is stored in `ArrayList<Animal>`.

## Project Structure

```
src
├── main     → Main.java
├── model    → Animal, Cow, Chicken, Goat
├── service  → FarmService
└── ui       → FarmManagementGUI
```

## How to Run

**Requirement:** JDK 8 or higher. The project uses only standard Java, so it works in any IDE.

First, clone or download this repository:


Then pick any one option below. In every IDE the idea is the same: create an empty Java project, copy the 4 folders (`main`, `model`, `service`, `ui`) into its `src` folder, and run `Main.java`.

### Eclipse

1. **File → New → Java Project**, give it a name, click **Finish**.
2. Copy the `main`, `model`, `service` and `ui` folders into the project's `src` folder.
3. Right click the project → **Refresh** (or press `F5`).
4. Right click `src/main/Main.java` → **Run As → Java Application**.

### NetBeans

1. **File → New Project → Java with Ant → Java Application** → Next.
2. Give a name and **untick "Create Main Class"** → Finish.
3. Copy the `main`, `model`, `service` and `ui` folders into the project's `src` folder.
4. Right click `Main.java` → **Run File** (or press `Shift + F6`).

### IntelliJ IDEA

1. **File → New → Project → Java**, choose a JDK, click **Create**.
2. Copy the `main`, `model`, `service` and `ui` folders into the project's `src` folder.
3. Open `Main.java` and click the green ▶ button next to `main`.

> **Note:** Make sure the 4 folders are directly inside `src` (for example `src/main/Main.java`). If the IDE shows package errors, check that `src` is set as the source folder.

## Author

**Rofat Ur Rahman**  
Department of Software Engineering
