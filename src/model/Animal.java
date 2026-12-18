package model;

/**
 * ABSTRACTION: Animal is an abstract class. It defines WHAT every animal
 * must be able to do, but each child class decides HOW.
 * ENCAPSULATION: all fields are private, accessed through getters/setters.
 */
public abstract class Animal {
    private String id;
    private String name;
    private double dailyFeedCost;

    public Animal(String id, String name, double dailyFeedCost) {
        this.id = id;
        this.name = name;
        this.dailyFeedCost = dailyFeedCost;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getDailyFeedCost() { return dailyFeedCost; }

    public void setName(String name) { this.name = name; }
    public void setDailyFeedCost(double dailyFeedCost) { this.dailyFeedCost = dailyFeedCost; }

    // Abstract methods: every child MUST implement these (POLYMORPHISM)
    public abstract double calculateDailyIncome();
    public abstract String getType();
    public abstract String getProductionInfo();
    public abstract void displayDetails();

    // Common method shared by all animals (INHERITANCE)
    public double calculateDailyProfit() {
        return calculateDailyIncome() - dailyFeedCost;
    }
}
