package Service;

import java.util.Scanner;

/* POLYMORPHISM (OOP): Implements the Operation interface for technician maintenance tasks */
/* SINGLE RESPONSIBILITY PRINCIPLE (SOLID): Only handles ATM maintenance operations */
public class MaintenanceOperation implements Operation {
    @Override
    public void execute(Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("*==== TECHNICIAN VIEW-ONLY MENU =====");
            System.out.println("1. View ATM Status");
            System.out.println("2. View Maintenance Needs");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String input = scanner.next().trim();
            int option = -1;
            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number 1-8.");
                continue;
            }

            switch (option) {
                case 1:
                    System.out.println("--- ATM STATUS ---");
                    System.out.println("Cash available: " + ATMState.getCashAmount());
                    System.out.println("Receipt paper count: " + ATMState.getPaperCount());
                    System.out.println("Ink level: " + ATMState.getInkLevel() + "%");
                    System.out.println("Hardware version: " + ATMState.getHardwareVersion());
                    System.out.println("Firmware version: " + ATMState.getFirmwareVersion());
                    System.out.println("Failed user attempts: " + ATMState.getFailedAttempts());
                    break;
                case 2:
                    System.out.println("--- MAINTENANCE NEEDS ---");
                    boolean needs = false;
                    if (ATMState.getCashAmount() < 200.0) {
                        System.out.println("- Low cash: replenish soon (current: " + ATMState.getCashAmount() + ")");
                        needs = true;
                    }
                    if (ATMState.getPaperCount() < 5) {
                        System.out.println("- Low receipt paper: refill recommended (current: " + ATMState.getPaperCount() + ")");
                        needs = true;
                    }
                    if (ATMState.getInkLevel() < 20) {
                        System.out.println("- Low ink level: refill recommended (current: " + ATMState.getInkLevel() + "%)");
                        needs = true;
                    }
                    if (ATMState.getFailedAttempts() > 5) {
                        System.out.println("- High failed user attempts: investigate users");
                        needs = true;
                    }
                    // Hardware/firmware notes: technicians can view but not apply upgrades here
                    System.out.println("- Hardware version: " + ATMState.getHardwareVersion());
                    System.out.println("- Firmware version: " + ATMState.getFirmwareVersion());
                    if (!needs) {
                        System.out.println("No immediate maintenance actions detected.");
                    }
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Choose 1-3.");
            }
        }
    }

    @Override
    public String getName() {
        return "Maintenance";
    }
}