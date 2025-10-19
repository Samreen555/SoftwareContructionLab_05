import java.util.Scanner;

public class Clock12Hour {
    private int hours;
    private int minutes;
    private boolean is24HourMode;
    private Scanner scanner;

    public Clock12Hour() {
        this.hours = 0;
        this.minutes = 0;
        this.is24HourMode = true; // Start in 24-hour mode
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n=== Clock System ===");
            System.out.println("Current Time: " + getTime());
            System.out.println("Mode: " + (is24HourMode ? "24-Hour" : "12-Hour"));
            System.out.println("1. Display current time");
            System.out.println("2. Tick (advance by 1 minute)");
            System.out.println("3. Set specific time");
            System.out.println("4. Reset time");
            System.out.println("5. Toggle 12/24 hour format");
            System.out.println("6. Exit application");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    displayCurrentTime();
                    break;
                case "2":
                    tick();
                    break;
                case "3":
                    setSpecificTime();
                    break;
                case "4":
                    reset();
                    break;
                case "5":
                    toggleFormat();
                    break;
                case "6":
                    System.out.println("Thank you for using the Clock Application. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please enter 1-6.");
            }
        }
    }

    public String getTime() {
        if (is24HourMode) {
            return String.format("%02d:%02d", hours, minutes);
        } else {
            return get12HourTime();
        }
    }

    private String get12HourTime() {
        int displayHours = hours % 12;
        if (displayHours == 0) {
            displayHours = 12;
        }
        String period = (hours < 12) ? "AM" : "PM";
        return String.format("%02d:%02d %s", displayHours, minutes, period);
    }

    public void displayCurrentTime() {
        System.out.println("Current time: " + getTime());
        if (!is24HourMode) {
            // Show both formats for reference
            System.out.println("(24-hour format: " + String.format("%02d:%02d", hours, minutes) + ")");
        }
    }

    public void tick() {
        minutes++;
        if (minutes >= 60) {
            minutes = 0;
            hours++;
            if (hours >= 24) {
                hours = 0;
            }
        }
        System.out.println("Time advanced by 1 minute. New time: " + getTime());
    }

    public void setSpecificTime() {
        try {
            if (is24HourMode) {
                setTime24Hour();
            } else {
                setTime12Hour();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter numbers only.");
        }
    }

    private void setTime24Hour() {
        System.out.print("Enter hours (0-23): ");
        int newHours = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter minutes (0-59): ");
        int newMinutes = Integer.parseInt(scanner.nextLine());

        if (isValidTime24(newHours, newMinutes)) {
            this.hours = newHours;
            this.minutes = newMinutes;
            System.out.println("Time set to: " + getTime());
        } else {
            System.out.println("Invalid time! Hours must be 0-23 and minutes must be 0-59.");
        }
    }

    private void setTime12Hour() {
        System.out.print("Enter hours (1-12): ");
        int newHours = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter minutes (0-59): ");
        int newMinutes = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter AM or PM: ");
        String period = scanner.nextLine().trim().toUpperCase();

        if (isValidTime12(newHours, newMinutes, period)) {
            convert12To24(newHours, newMinutes, period);
            System.out.println("Time set to: " + getTime());
        } else {
            System.out.println("Invalid time! Hours must be 1-12, minutes 0-59, and period AM/PM.");
        }
    }

    private void convert12To24(int hours12, int minutes, String period) {
        if (period.equals("AM")) {
            this.hours = (hours12 == 12) ? 0 : hours12;
        } else { // PM
            this.hours = (hours12 == 12) ? 12 : hours12 + 12;
        }
        this.minutes = minutes;
    }

    public void reset() {
        if (is24HourMode) {
            this.hours = 0;
            this.minutes = 0;
        } else {
            // Reset to 12:00 AM in 12-hour mode
            this.hours = 0;
            this.minutes = 0;
        }
        System.out.println("Clock reset to: " + getTime());
    }

    public void toggleFormat() {
        is24HourMode = !is24HourMode;
        System.out.println("Switched to " + (is24HourMode ? "24-hour" : "12-hour") + " format");
        System.out.println("Current time: " + getTime());
    }

    private boolean isValidTime24(int hours, int minutes) {
        return hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59;
    }

    private boolean isValidTime12(int hours, int minutes, String period) {
        return hours >= 1 && hours <= 12 &&
                minutes >= 0 && minutes <= 59 &&
                (period.equals("AM") || period.equals("PM"));
    }

    public static void main(String[] args) {
        Clock12Hour clock = new Clock12Hour();
        clock.displayMenu();
    }
}