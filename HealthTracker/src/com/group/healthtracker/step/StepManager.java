package com.group.healthtracker.step;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StepManager {

    private List<Step> stepList;

    public StepManager() {
        this.stepList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public Step getStepByDate(String date) {
        for (Step s : this.stepList) {
            if (s.getDate().equals(date)) {
                return s; // Found
            }
        }
        return null; // Not found
    }

    // Remove existing record (for overwriting)
    public void removeStep(Step step) {
        if (this.stepList.contains(step)) {
            this.stepList.remove(step);
            System.out.println(">> Previous record removed.");
        }
    }

    // Add new step record
    public void addStep(String date, int count) {
        Step newStep = new Step(date, count);
        this.stepList.add(newStep);
        System.out.println("Result: Step record added successfully.");
    }

    // Display all records (sorted by date)
    public void displayAllSteps() {
        System.out.println("\n==== Step Records ====");
        
        // Sort by date
        if (!this.stepList.isEmpty()) {
            Collections.sort(this.stepList);
        }

        if (this.stepList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Step s : this.stepList) {
                s.display();
            }
        }
    }
}