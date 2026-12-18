package model;

/** INHERITANCE: Goat extends Animal. Income comes from milk; weight is also tracked. */
public class Goat extends Animal {
    private double weightKg;
    private double milkLiters;
    private double pricePerLiter;

    public Goat(String id, String name, double dailyFeedCost,
                double weightKg, double milkLiters, double pricePerLiter) {
        super(id, name, dailyFeedCost);
        this.weightKg = weightKg;
        this.milkLiters = milkLiters;
        this.pricePerLiter = pricePerLiter;
    }

    public double getWeightKg() { return weightKg; }
    public double getMilkLiters() { return milkLiters; }
    public double getPricePerLiter() { return pricePerLiter; }

    @Override
    public double calculateDailyIncome() {
        return milkLiters * pricePerLiter;
    }

    @Override
    public String getType() { return "Goat"; }

    @Override
    public String getProductionInfo() {
        return String.format("%.1f kg | %.1f L milk/day @ %.2f Tk", weightKg, milkLiters, pricePerLiter);
    }

    @Override
    public void displayDetails() {
        System.out.println("Goat ID: " + getId() + ", Name: " + getName());
        System.out.println("Info: " + getProductionInfo());
        System.out.println("Daily Profit: " + calculateDailyProfit());
    }
}
