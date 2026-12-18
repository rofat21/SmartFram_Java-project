🐄 Smart Farm Management System
A Java Swing desktop app to manage farm animals (Cow, Chicken, Goat), track daily production and feed cost, and calculate profit / loss.

Built with the 4 OOP pillars and ArrayList only (no database).

Features
Add, Update, Delete, Search animals
Filter by animal type
Auto calculation of daily income, feed cost and profit / loss
Dashboard with total animals, income, cost and net profit
OOP Concepts
Pillar	Usage
Abstraction	Animal abstract class
Inheritance	Cow, Chicken, Goat extend Animal
Encapsulation	Private fields with getters / setters
Polymorphism	calculateDailyIncome() overridden in each class
Data is stored in ArrayList<Animal>.

Project Structure
src
├── main     → Main.java
├── model    → Animal, Cow, Chicken, Goat
├── service  → FarmService
└── ui       → FarmManagementGUI
How to Run
Clone the repo and open it in IntelliJ IDEA / Eclipse (JDK 17+)
Run src/main/Main.java
Author
Rofat Ur Rahman
Department of Software Engineering
