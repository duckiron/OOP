package com.group.healthtracker.weight;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class WeightManager {

    private List<Weight> weightList;

    public WeightManager() {
        this.weightList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public Weight getWeightByDate(String date) {
        for (Weight w : this.weightList) {
            if (w.getDate().equals(date)) {
                return w;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeWeight(Weight weight) {
        if (this.weightList.contains(weight)) {
            this.weightList.remove(weight);
            System.out.println(">> Previous weight record removed.");
        }
    }

    // Add new weight record
    public void addWeight(String date, double weight) {
        Weight newRecord = new Weight(date, weight);
        this.weightList.add(newRecord);
        System.out.println("Result: Weight record added successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAllWeights() {
        System.out.println("\n==== Weight Records ====");
        
        // Sort list if not empty
        if (!this.weightList.isEmpty()) {
            Collections.sort(this.weightList);
        }

        if (this.weightList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Weight w : this.weightList) {
                w.display();
            }
        }
    }
}