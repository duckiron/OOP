package Tracker;

import Model.HealthRecord;

public class ScreenTimeTracker extends HealthRecord {

    private int minutes;   // Screen time duration in minutes

    // Constructor: Initializes the date and screen time minutes
    public ScreenTimeTracker(String date, int minutes) {
        super(date);
        this.minutes = minutes;
    }

    // Getters & Setters
    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Screen Time] "
                + ", Duration: " + minutes + " minutes";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}