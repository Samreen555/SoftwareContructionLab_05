import java.util.Scanner;

public class Clock24Hour {
    private int hours;
    private int minutes;
    private Scanner scanner;

    public Clock24Hour() {
        this.hours = 0;
        this.minutes = 0;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\n=== 24-Hour Clock System ===");
            System.out.println("Current Time: " + getTime());
            System.out.println("1. Display current time");
            System.out.println("2. Tick (advance by 1 minute)");
            System.out.println("3. Set specific time");
            System.out.println("4. Reset to 00:00");
            System.out.println("5. Exit application");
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
                    System.out.println("Thank you for using the Clock Application. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice! Please enter 1-5.");
            }
        }
    }

    public String getTime() {
        return String.format("%02d:%02d", hours, minutes);
    }

    public void displayCurrentTime() {
        System.out.println("Current time: " + getTime());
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
            System.out.print("Enter hours (0-23): ");
            int newHours = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter minutes (0-59): ");
            int newMinutes = Integer.parseInt(scanner.nextLine());

            if (isValidTime(newHours, newMinutes)) {
                this.hours = newHours;
                this.minutes = newMinutes;
                System.out.println("Time set to: " + getTime());
            } else {
                System.out.println("Invalid time! Hours must be 0-23 and minutes must be 0-59.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter numbers only.");
        }
    }

    public void reset() {
        this.hours = 0;
        this.minutes = 0;
        System.out.println("Clock reset to: " + getTime());
    }

    private boolean isValidTime(int hours, int minutes) {
        return hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59;
    }

    public static void main(String[] args) {
        Clock24Hour clock = new Clock24Hour();
        clock.displayMenu();
    }
}