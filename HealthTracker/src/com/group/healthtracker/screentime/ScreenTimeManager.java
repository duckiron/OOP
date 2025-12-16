package com.group.healthtracker.screentime;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class ScreenTimeManager {

    private List<ScreenTime> stList;

    public ScreenTimeManager() {
        this.stList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public ScreenTime getScreenTimeByDate(String date) {
        for (ScreenTime st : this.stList) {
            if (st.getDate().equals(date)) {
                return st;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeScreenTime(ScreenTime st) {
        if (this.stList.contains(st)) {
            this.stList.remove(st);
            System.out.println(">> Previous screen time record removed.");
        }
    }

    // Add new screen time record
    public void addScreenTime(String date, int minutes) {
        ScreenTime newST = new ScreenTime(date, minutes);
        this.stList.add(newST);
        System.out.println("Result: Screen time recorded successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAll() {
        System.out.println("\n==== Screen Time Records ====");
        
        // Sort list if not empty
        if (!this.stList.isEmpty()) {
            Collections.sort(this.stList);
        }

        if (this.stList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (ScreenTime st : this.stList) {
                st.display();
            }
        }
    }
}