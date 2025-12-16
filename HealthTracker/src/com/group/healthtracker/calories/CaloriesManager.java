package com.group.healthtracker.calories;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class CaloriesManager {

    private List<Calories> calList;

    public CaloriesManager() {
        this.calList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public Calories getCaloriesByDate(String date) {
        for (Calories c : this.calList) {
            if (c.getDate().equals(date)) {
                return c;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeCalories(Calories calories) {
        if (this.calList.contains(calories)) {
            this.calList.remove(calories);
            System.out.println(">> Previous calories record removed.");
        }
    }

    // Add new calories record
    public void addCalories(String date, int amount) {
        Calories newCal = new Calories(date, amount);
        this.calList.add(newCal);
        System.out.println("Result: Calories recorded successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAll() {
        System.out.println("\n==== Calories Records ====");
        
        // Sort list if not empty
        if (!this.calList.isEmpty()) {
            Collections.sort(this.calList);
        }

        if (this.calList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Calories c : this.calList) {
                c.display();
            }
        }
    }
}