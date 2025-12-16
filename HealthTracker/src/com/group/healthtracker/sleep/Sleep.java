package com.group.healthtracker.sleep;

import com.group.healthtracker.base.HealthRecord;

public class Sleep extends HealthRecord {

    private double hours; // Sleep duration in hours

    public Sleep(String date, double hours) {
        super(date);          // Pass date to parent
        this.hours = hours;   // Initialize local variable
    }

    public double getHours() {
        return this.hours;
    }

    @Override
    public String toString() {
        return super.toString() + " | Sleep: " + this.hours + " hours";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}