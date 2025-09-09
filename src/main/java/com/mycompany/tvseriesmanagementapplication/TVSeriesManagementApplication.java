
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tvseriesmanagementapplication;
import java.util.Scanner;
import java.util.ArrayList;


/**
 *
 * @author sunka
 */
public class TVSeriesManagementApplication {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("***************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();

        if (!choice.equals("1")) {
            System.out.println("Exiting application...");
            return;
        }

        boolean running = true;
        while (running) {
            printMenu();
            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.println("Capture Series (functionality not yet implemented).");
                    break;
                case "2":
                    System.out.println("Search Series (functionality not yet implemented).");
                    break;
                case "3":
                    System.out.println("Update Series (functionality not yet implemented).");
                    break;
                case "4":
                    System.out.println("Delete Series (functionality not yet implemented).");
                    break;
                case "5":
                    System.out.println("Print Series Report (functionality not yet implemented).");
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // --- Menu ---
    private static void printMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction.");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025.");
        System.out.println("(6) Exit Application.");
        System.out.print("Enter your choice: ");
    }
}
