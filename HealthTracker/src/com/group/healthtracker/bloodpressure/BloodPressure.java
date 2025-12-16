package com.group.healthtracker.bloodpressure;

import com.group.healthtracker.base.HealthRecord;

public class BloodPressure extends HealthRecord {

    private int systolic;   // Systolic (High)
    private int diastolic;  // Diastolic (Low)

    public BloodPressure(String date, int systolic, int diastolic) {
        super(date);
        this.systolic = systolic;
        this.diastolic = diastolic;
    }

    public int getSystolic() { return this.systolic; }
    public int getDiastolic() { return this.diastolic; }

    @Override
    public String toString() {
        return super.toString() + " | Blood Pressure: " + this.systolic + "/" + this.diastolic + " mmHg";
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }
}