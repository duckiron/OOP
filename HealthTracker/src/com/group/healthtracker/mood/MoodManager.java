package com.group.healthtracker.mood;

import java.util.ArrayList;
import java.util.Collections; // For sorting
import java.util.List;

public class MoodManager {

    private List<Mood> moodList;

    public MoodManager() {
        this.moodList = new ArrayList<>();
    }

    // Find record by date (for duplicate check)
    public Mood getMoodByDate(String date) {
        for (Mood m : this.moodList) {
            if (m.getDate().equals(date)) {
                return m;
            }
        }
        return null;
    }

    // Remove existing record
    public void removeMood(Mood mood) {
        if (this.moodList.contains(mood)) {
            this.moodList.remove(mood);
            System.out.println(">> Previous mood record removed.");
        }
    }

    // Add new mood record
    public void addMood(String date, int level, String type) {
        Mood newMood = new Mood(date, level, type);
        this.moodList.add(newMood);
        System.out.println("Result: Mood recorded successfully.");
    }

    // Display all records (Sorted by Date)
    public void displayAllMoods() {
        System.out.println("\n==== Mood Records ====");
        
        // Sort list if not empty
        if (!this.moodList.isEmpty()) {
            Collections.sort(this.moodList);
        }

        if (this.moodList.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Mood m : this.moodList) {
                m.display();
            }
        }
    }
}