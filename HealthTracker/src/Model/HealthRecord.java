package Model;

public abstract class HealthRecord {

    // Protected variable so subclasses can access it
    protected String date;

    // Constructor
    public HealthRecord(String date) {
        this.date = formatDate(date);
    }

    // Method to normalize date format to YYYY-MM-DD
    protected String formatDate(String raw) {
        // Check if input is null or empty
        if (raw == null || raw.trim().length() == 0) {
            return "";
        }

        // Replace spaces with hyphens
        String formatted = raw.trim().replace(" ", "-");

        // Check if it matches the standard format (YYYY-MM-DD)
        if (formatted.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return formatted;
        }

        // Handle simple separation logic
        String[] parts = formatted.split("-");
        
        // If we have 3 parts (Year, Month, Day)
        if (parts.length == 3) {
            String y = parts[0];
            // Add leading zero if needed
            String m = (parts[1].length() == 1) ? "0" + parts[1] : parts[1];
            String d = (parts[2].length() == 1) ? "0" + parts[2] : parts[2];
            
            return y + "-" + m + "-" + d;
        }

        // Return original if formatting fails
        return raw;
    }

    // Getter for date
    public String getDate() {
        return date;
    }

    // Abstract method: All subclasses must implement how to display themselves
    public abstract void display();

    // Override toString to provide a basic string representation
    @Override
    public String toString() {
        return "Record Date: " + date;
    }
}