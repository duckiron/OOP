package Tracker;

import Model.HealthRecord;

public class WeightTracker extends HealthRecord {

    private double weight;   // Weight in kilograms (kg)

    // Constructor: Initializes the date and weight
    public WeightTracker(String date, double weight) {
        super(date);
        this.weight = weight;
    }

    // Getters & Setters
    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Override toString() to return a formatted string representation
    @Override
    public String toString() {
        return "[Weight] "
                + ", Weight: " + weight + " kg";
    }

    // Override display() to print the record using toString()
    @Override
    public void display() {
        System.out.println(toString());
    }
}