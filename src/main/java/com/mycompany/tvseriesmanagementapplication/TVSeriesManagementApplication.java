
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
    private static final Series seriesModel = new Series(); // Use this instance
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("***************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();

        if (!input.equals("1")) {
            System.out.println("Exiting application. Goodbye!");
            return;
        }

        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> seriesModel.captureSeries(null); // null because the method asks for input
                case 2 -> seriesModel.searchSeries(null);
                case 3 -> seriesModel.updateSeries(null, null, null, null);
                case 4 -> seriesModel.deleteSeries(null);
                case 5 -> seriesModel.printReport();
                case 6 -> System.out.println("Exiting application. Goodbye!");
                default -> System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 6);
    }

    private static void showMenu() {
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
