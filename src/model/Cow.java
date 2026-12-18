package model;

/** INHERITANCE: Cow extends Animal. Income comes from milk. */
public class Cow extends Animal {
    private double milkLiters;
    private double pricePerLiter;

    public Cow(String id, String name, double dailyFeedCost,
               double milkLiters, double pricePerLiter) {
        super(id, name, dailyFeedCost);
        this.milkLiters = milkLiters;
        this.pricePerLiter = pricePerLiter;
    }

    public double getMilkLiters() { return milkLiters; }
    public double getPricePerLiter() { return pricePerLiter; }

    @Override
    public double calculateDailyIncome() {
        return milkLiters * pricePerLiter;
    }

    @Override
    public String getType() { return "Cow"; }

    @Override
    public String getProductionInfo() {
        return String.format("%.1f L milk/day @ %.2f Tk", milkLiters, pricePerLiter);
    }

    @Override
    public void displayDetails() {
        System.out.println("Cow ID: " + getId() + ", Name: " + getName());
        System.out.println("Milk: " + getProductionInfo());
        System.out.println("Daily Profit: " + calculateDailyProfit());
    }
}
