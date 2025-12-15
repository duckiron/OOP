package Tracker;

import Model.HealthRecord;

public class StepTracker extends HealthRecord {

    private int steps;  // Number of steps taken

    // Constructor: Initializes the date and step count
    public StepTracker(String date, int steps) {
        super(date);
        this.steps = steps;
    }

    // Getters & Setters
    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Steps] "
                + ", Count: " + steps + " steps";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}