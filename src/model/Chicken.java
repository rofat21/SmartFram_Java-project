package model;

/** INHERITANCE: Chicken extends Animal. Income comes from eggs. */
public class Chicken extends Animal {
    private int eggsPerDay;
    private double pricePerEgg;

    public Chicken(String id, String name, double dailyFeedCost,
                   int eggsPerDay, double pricePerEgg) {
        super(id, name, dailyFeedCost);
        this.eggsPerDay = eggsPerDay;
        this.pricePerEgg = pricePerEgg;
    }

    public int getEggsPerDay() { return eggsPerDay; }
    public double getPricePerEgg() { return pricePerEgg; }

    @Override
    public double calculateDailyIncome() {
        return eggsPerDay * pricePerEgg;
    }

    @Override
    public String getType() { return "Chicken"; }

    @Override
    public String getProductionInfo() {
        return String.format("%d eggs/day @ %.2f Tk", eggsPerDay, pricePerEgg);
    }

    @Override
    public void displayDetails() {
        System.out.println("Chicken ID: " + getId() + ", Name: " + getName());
        System.out.println("Eggs: " + getProductionInfo());
        System.out.println("Daily Profit: " + calculateDailyProfit());
    }
}
