package UI;

public class MenuSystem {

    // Method to display the main menu options
    public static void displayMainMenu() {
        System.out.println("\n==== Health Tracker ====");
        System.out.println("1. Record");
        System.out.println("2. Output Records");
        System.out.println("3. Exit");
    }

    // Method to display the specific recording options
    // This is used when the user selects 'Record'
    public static void displayRecordMenu() {
        System.out.println("\n== What data do you want to input? ==");
        System.out.println("1. Steps");
        System.out.println("2. Calories");
        System.out.println("3. Sleep");
        System.out.println("4. Screen Time");
        System.out.println("5. Weight");
        System.out.println("6. Blood Pressure");
        System.out.println("7. Mood");
        System.out.println("8. Water Intake");
    }
}