package Tracker;

import Model.HealthRecord;

public class SleepTracker extends HealthRecord {

    private double hours;   // Sleep duration in hours

    // Constructor: Initializes the date and sleep duration
    public SleepTracker(String date, double hours) {
        super(date);
        this.hours = hours;
    }

    // Getters & Setters
    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Sleep] "
                + ", Duration: " + hours + " hours";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}