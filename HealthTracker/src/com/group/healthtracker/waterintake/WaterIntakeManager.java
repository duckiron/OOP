package com.group.healthtracker.waterintake;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class WaterIntakeManager {

    private List<WaterIntake> intakeList;

    public WaterIntakeManager() {
        this.intakeList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public WaterIntake getWaterIntakeByDate(String date) {
        for (WaterIntake w : this.intakeList) {
            if (w.getDate().equals(date)) {
                return w;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeWaterIntake(WaterIntake w) {
        if (this.intakeList.contains(w)) {
            this.intakeList.remove(w);
            System.out.println(">> Previous water intake record removed.");
        }
    }

    // Add new water intake record
    public void addWaterIntake(String date, int amount) {
        WaterIntake newRecord = new WaterIntake(date, amount);
        this.intakeList.add(newRecord);
        System.out.println("Result: Water intake recorded successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAll() {
        System.out.println("\n==== Water Intake Records ====");
        
        // Sort list if not empty
        if (!this.intakeList.isEmpty()) {
            Collections.sort(this.intakeList);
        }

        if (this.intakeList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (WaterIntake w : this.intakeList) {
                w.display();
            }
        }
    }
}