package Tracker;

import Model.HealthRecord;

public class CaloriesTracker extends HealthRecord {

    private int calories;   // Amount in kcal

    // Constructor: Initializes the date and calories
    public CaloriesTracker(String date, int calories) {
        super(date); // Pass date to the parent class
        this.calories = calories;
    }

    // Getters & Setters
    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Calories] "
                + ", Amount: " + calories + " kcal";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}