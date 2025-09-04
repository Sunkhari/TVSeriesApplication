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
    private static final ArrayList<SeriesModel> seriesList = new ArrayList<>();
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
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    printSeriesReport();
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

    // Menu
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

    // Capture
    private static void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("********************************");

        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        int age = promptValidAge();

        System.out.print("Enter the number of episodes for " + name + ": ");
        int episodes = Integer.parseInt(scanner.nextLine());

        seriesList.add(new SeriesModel(id, name, age, episodes));
        System.out.println("Series processed successfully!!!");
    }

    // Validate Age Restriction (2–18)
    private static int promptValidAge() {
        int age = -1;
        boolean valid = false;
        while (!valid) {
            System.out.print("Enter the series age restriction: ");
            String input = scanner.nextLine();
            try {
                age = Integer.parseInt(input);
                if (age >= 2 && age <= 18) {
                    valid = true;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }
        return age;
    }

    // Search
    private static void searchSeries() {
        System.out.print("Enter series ID to search: Snow Ball, The Woman King.");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getSeriesID().equals(id)) {
                System.out.println("Series found!");
                System.out.println("ID: " + s.getSeriesID());
                System.out.println("Name: " + s.getSeriesName());
                System.out.println("Age Restriction: " + s.getSeriesAge());
                System.out.println("Episodes: " + s.getNumberOfEpisodes());
                return;
            }
        }
        System.out.println("Series with ID " + id + " not found.");
    }

    // Update
    private static void updateSeries() {
        System.out.print("Enter series ID to update age restriction: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getSeriesID().equals(id)) {
                int newAge = promptValidAge();
                s.setSeriesAge(newAge);
                System.out.println("Series age restriction updated successfully.");
                return;
            }
        }
        System.out.println("Series with ID " + id + " not found.");
    }

    // Delete
    private static void deleteSeries() {
        System.out.print("Enter series ID to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.getSeriesID().equals(id)) {
                seriesList.remove(s);
                System.out.println("Series deleted successfully.");
                return;
            }
        }
        System.out.println("Series with ID " + id + " not found.");
    }

    // Print Report
    private static void printSeriesReport() {
        System.out.println("\n-------------------------------------------------");
        System.out.println("LATEST SERIES REPORT - 2025");
        System.out.println("-------------------------------------------------");

        if (seriesList.isEmpty()) {
            System.out.println("No series found in the system.");
        } else {
            int count = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("Series " + count);
                System.out.println("-------------------------------------------------");
                System.out.println("SERIES ID: " + s.getSeriesID());
                System.out.println("SERIES NAME: " + s.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + s.getSeriesAge());
                System.out.println("NUMBER OF EPISODES: " + s.getNumberOfEpisodes());
                System.out.println();
                count++;
            }
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Enter (1) to launch menu or any other key to exit");
    }
}


   