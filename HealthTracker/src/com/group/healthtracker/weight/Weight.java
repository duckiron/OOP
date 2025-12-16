package com.group.healthtracker.weight;

import com.group.healthtracker.base.HealthRecord;

/**
 * Weight Entity Class
 * Represents a single daily record of body weight.
 * Inherits from HealthRecord.
 */
public class Weight extends HealthRecord {

    private double weight;   // Weight in kilograms (kg)

    // Constructor: Initializes date and weight
    public Weight(String date, double weight) {
        super(date);            // Pass date to parent
        this.weight = weight;   // Initialize local variable with 'this'
    }

    // Getters & Setters
    public double getWeight() {
        return this.weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Override toString() to return formatted string
    @Override
    public String toString() {
        // Example: "Date: 2025-12-16 | Weight: 98.0 kg"
        return super.toString() + " | Weight: " + this.weight + " kg";
    }

    // Override display() implementation
    @Override
    public void display() {
        System.out.println(this.toString());
    }
}