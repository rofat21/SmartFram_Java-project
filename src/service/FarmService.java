package service;

import java.util.ArrayList;
import model.Animal;

/** Business logic layer. All data is stored in one ArrayList<Animal> (mixed types). */
public class FarmService {
    private ArrayList<Animal> animals = new ArrayList<>();

    public boolean addAnimal(Animal animal) {
        if (searchAnimal(animal.getId()) != null) {
            return false;
        }
        animals.add(animal);
        return true;
    }

    public ArrayList<Animal> getAllAnimals() {
        return animals;
    }

    public Animal searchAnimal(String id) {
        for (Animal a : animals) {
            if (a.getId().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    /** Replaces the old record that has the same ID with the new one. */
    public boolean updateAnimal(Animal updated) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getId().equalsIgnoreCase(updated.getId())) {
                animals.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAnimal(String id) {
        Animal a = searchAnimal(id);
        if (a != null) {
            animals.remove(a);
            return true;
        }
        return false;
    }

    public ArrayList<Animal> filterByType(String type) {
        if (type == null || type.equals("All")) {
            return animals;
        }
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animals) {
            if (a.getType().equalsIgnoreCase(type)) {
                result.add(a);
            }
        }
        return result;
    }

    public int getTotalAnimals() {
        return animals.size();
    }

    public double getTotalDailyIncome() {
        double total = 0;
        for (Animal a : animals) {
            total += a.calculateDailyIncome(); // polymorphic call
        }
        return total;
    }

    public double getTotalDailyCost() {
        double total = 0;
        for (Animal a : animals) {
            total += a.getDailyFeedCost();
        }
        return total;
    }

    public double getNetProfit() {
        return getTotalDailyIncome() - getTotalDailyCost();
    }
}
