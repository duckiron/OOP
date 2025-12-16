package com.group.healthtracker.base;

public abstract class HealthRecord implements Comparable<HealthRecord> {

    protected String date;

    public HealthRecord(String date) {
        this.date = this.formatDate(date);
    }

    protected String formatDate(String raw) {
        if (raw == null || raw.trim().length() == 0) return "";
        String formatted = raw.trim().replace(" ", "-");
        
        // Standard format check (YYYY-MM-DD)
        if (formatted.matches("\\d{4}-\\d{2}-\\d{2}")) return formatted;
        
        // Logic to pad zeros (e.g., 2025-12-1 -> 2025-12-01)
        String[] parts = formatted.split("-");
        if (parts.length == 3) {
            String y = parts[0];
            String m = (parts[1].length() == 1) ? "0" + parts[1] : parts[1];
            String d = (parts[2].length() == 1) ? "0" + parts[2] : parts[2];
            return y + "-" + m + "-" + d;
        }
        return raw;
    }

    public String getDate() {
        return this.date;
    }

    // Sorting logic based on date
    @Override
    public int compareTo(HealthRecord other) {
        return this.date.compareTo(other.date);
    }

    public abstract void display();
    
    @Override
    public String toString() {
        return "Record Date: " + this.date;
    }
}