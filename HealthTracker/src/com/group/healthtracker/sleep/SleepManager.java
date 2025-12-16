package com.group.healthtracker.sleep;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class SleepManager {

    private List<Sleep> sleepList;

    public SleepManager() {
        this.sleepList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public Sleep getSleepByDate(String date) {
        for (Sleep s : this.sleepList) {
            if (s.getDate().equals(date)) {
                return s;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeSleep(Sleep sleep) {
        if (this.sleepList.contains(sleep)) {
            this.sleepList.remove(sleep);
            System.out.println(">> Previous record removed.");
        }
    }

    // Add new sleep record
    public void addSleep(String date, double hours) {
        Sleep newSleep = new Sleep(date, hours);
        this.sleepList.add(newSleep);
        System.out.println("Result: Sleep record added successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAllSleeps() {
        System.out.println("\n==== Sleep Records ====");
        
        // Sort list if not empty
        if (!this.sleepList.isEmpty()) {
            Collections.sort(this.sleepList);
        }

        if (this.sleepList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Sleep s : this.sleepList) {
                s.display();
            }
        }
    }
}