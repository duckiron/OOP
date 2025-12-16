package com.group.healthtracker.step;

import com.group.healthtracker.base.HealthRecord;

/**
 * Step Entity Class
 * Represents a single daily record of step count.
 * Inherits from HealthRecord to utilize common date functionality.
 */
public class Step extends HealthRecord {

    // Private variable for encapsulation
    private int steps; 

    // Constructor: Initializes the date (via parent) and step count
    public Step(String date, int steps) {
        super(date);        // Call parent constructor (HealthRecord)
        this.steps = steps; // Explicit usage of 'this'
    }

    // Getter
    public int getSteps() {
        return this.steps;
    }

    // Setter
    public void setSteps(int steps) {
        this.steps = steps;
    }

    // Override toString to include date (from parent) and step count
    @Override
    public String toString() {
        // Example output: "Date: 2025-12-16 | Steps: 5000"
        return super.toString() + " | Steps: " + this.steps;
    }

    // Override display method for Polymorphism
    @Override
    public void display() {
        System.out.println(this.toString());
    }
}