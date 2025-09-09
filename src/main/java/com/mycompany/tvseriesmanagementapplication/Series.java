/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication;

import java.util.ArrayList;
import java.util.Optional;

/**
 *
 * @author sunka
 */
public class Series {
   private final ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public void captureSeries(SeriesModel series) {
        seriesList.add(series);
    }

    public Optional<SeriesModel> searchSeries(String seriesId) {
        return seriesList.stream()
                .filter(s -> s.getSeriesID().equalsIgnoreCase(seriesId))
                .findFirst();
    }

    public boolean updateSeries(String seriesId, String name, String age, String episodes) {
        Optional<SeriesModel> seriesOpt = searchSeries(seriesId);
        if (seriesOpt.isPresent()) {
            SeriesModel s = seriesOpt.get();
            if (name != null && !name.isEmpty()) s.setSeriesName(name);
            int Age = 0;
            if (age != null && !age.isEmpty()) s.setSeriesAge(Age);
            int NumberOfEpisodes = 0;
            if (episodes != null && !episodes.isEmpty()) s.setNumberOfEpisodes(NumberOfEpisodes);
            return true;
        }
        return false;
    }

    public boolean deleteSeries(String seriesId) {
        Optional<SeriesModel> seriesOpt = searchSeries(seriesId);
        if (seriesOpt.isPresent()) {
            seriesList.remove(seriesOpt.get());
            return true;
        }
        return false;
    }

    public String seriesReport() {
        if (seriesList.isEmpty()) return "No series available.";
        StringBuilder report = new StringBuilder("=== SERIES REPORT ===\n");
        for (SeriesModel s : seriesList) {
            report.append(s.toString()).append("\n");
        }
        return report.toString();
    }

    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static boolean isAgeRestriction_AgeValid(String str) {
        if (!isNumeric(str)) return false;
        int age = Integer.parseInt(str);
        return age >= 2 && age <= 18;
    }
    
    public static boolean SeriesAgeRestriction_AgeInValid(String str) {
          if (!isNumeric(str)) return false;
        int age = Integer.parseInt(str);
        return age >= 2 && age <= 18;
     }
         
  
         
         
     }
         
     



    

 
    

