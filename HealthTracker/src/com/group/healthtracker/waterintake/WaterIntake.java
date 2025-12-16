package com.group.healthtracker.waterintake;

import com.group.healthtracker.base.HealthRecord;

public class WaterIntake extends HealthRecord {

    private int amount; // WaterIntake (ml)

    public WaterIntake(String date, int amount) {
        super(date);
        this.amount = amount;
    }

    public int getAmount() {
        return this.amount;
    }

    @Override
    public String toString() {
        return super.toString() + " | Water Intake: " + this.amount + " ml";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}