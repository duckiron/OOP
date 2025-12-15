package Tracker;

import Model.HealthRecord;

public class WaterIntakeTracker extends HealthRecord {

    private int water;  // Water intake amount in milliliters (ml)

    // Constructor: Initializes the date and water intake
    public WaterIntakeTracker(String date, int water) {
        super(date);
        this.water = water;
    }

    // Getters & Setters
    public int getWater() {
        return water;
    }

    public void setWater(int water) {
        this.water = water;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Water Intake] "
                + ", Amount: " + water + " ml";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}