package com.group.healthtracker.calories;

import com.group.healthtracker.base.HealthRecord;

public class Calories extends HealthRecord {

    private int amount; // Intake amount (kcal)

    public Calories(String date, int amount) {
        super(date);
        this.amount = amount;
    }

    public int getAmount() { return this.amount; }

    @Override
    public String toString() {
        return super.toString() + " | Calories: " + this.amount + " kcal";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}