/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

/**
 *
 * @author sunka
 */
public class Series {
    final ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public void captureSeries(SeriesModel model) {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("************************");

        System.out.print("Enter the series id: 101 ");
        String seriesId = scanner.nextLine();

        System.out.print("Enter the series name: Snow Ball, The Woman King. ");
        String seriesName = scanner.nextLine();

        String ageStr;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            ageStr = scanner.nextLine();
            if (Series.SeriesAgeRestriction_AgeValid(ageStr)) break;
            System.out.println("You have entered an incorrect series age!!!");
            System.out.print("Please re-enter the series age >> ");
        }
        int seriesAge = Integer.parseInt(ageStr);

        System.out.print("Enter the number of episodes: ");
        int numberOfEpisodes = Integer.parseInt(scanner.nextLine());

        seriesList.add(new SeriesModel(seriesId, seriesName, seriesAge, numberOfEpisodes));
        System.out.println("Series processed successfully!!!");
    }

    public void searchSeries(String s01) {
        System.out.print("Enter the series id to search: 101 ");
        String id = scanner.nextLine();
        Optional<SeriesModel> result = seriesList.stream()
                .filter(s -> s.getSeriesID().equalsIgnoreCase(id))
                .findFirst();

        result.ifPresentOrElse(
                s -> System.out.println("Series found:\n" + s),
                () -> System.out.println("Series not found.")
        );
    }

    public void updateSeries(String s002, String new_Name, String string, String string1) {
        System.out.print("Enter the series id to update: 101");
        String id = scanner.nextLine();

        String ageStr;
        while (true) {
            System.out.print("Enter the new age restriction: ");
            ageStr = scanner.nextLine();
            if (Series.SeriesAgeRestriction_AgeValid(ageStr)) break;
            System.out.println("You have entered an incorrect series age!!!");
        }
        int newAge = Integer.parseInt(ageStr);

        Optional<SeriesModel> result = seriesList.stream()
                .filter(s -> s.getSeriesID().equalsIgnoreCase(id))
                .findFirst();

        if (result.isPresent()) {
            result.get().setSeriesAge(newAge);
            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series not found.");
        }
    }

    public void deleteSeries(String s003) {
        System.out.print("Enter the series id to delete: 101");
        String id = scanner.nextLine();

        Optional<SeriesModel> result = seriesList.stream()
                .filter(s -> s.getSeriesID().equalsIgnoreCase(id))
                .findFirst();

        if (result.isPresent()) {
            seriesList.remove(result.get());
            System.out.println("Series deleted successfully!");
        } else {
            System.out.println("Series not found.");
        }
    }

    public void printReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            System.out.println("=== SERIES REPORT - 2025 ===");
            int count = 1;
            for (SeriesModel s : seriesList) {
                System.out.println("Series " + count++);
                System.out.println(s);
            }
        }
    }

    // Validation helpers
    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static boolean SeriesAgeRestriction_AgeValid(String str) {
        if (!isNumeric(str)) return false;
        int age = Integer.parseInt(str);
        return age >= 2 && age <= 18;
    }
    
    public static boolean SeriesAgeRestriction_AgeInValid(String str) {
    // If not numeric, it's invalid
    if (!isNumeric(str)) return true;

    int age = Integer.parseInt(str);

    // If age is outside 18–30, it's invalid
    return age < 18 || age > 30;
}
    
    
}

 


    

