/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author sunka
 */
public class SeriesTest {
    private Series series;

    @BeforeEach
    void setUp() {
        series = new Series();
    }

    @Test
    void testAddSeriesAndSearch() {
        // Arrange
        SeriesModel model = new SeriesModel("101", "The Woman King", 16, 30);

        // Act
        series.seriesList.add(model); // bypass captureSeries to avoid scanner
        Optional<SeriesModel> result = series.seriesList.stream()
                .filter(s -> s.getSeriesID().equalsIgnoreCase("101"))
                .findFirst();

        // Assert
        assertTrue(result.isPresent(), "Series should be found in list");
        assertEquals("The Woman King", result.get().getSeriesName(), "Name should match");
    }

    @Test
    void testUpdateSeriesAge() {
        // Arrange
        SeriesModel model = new SeriesModel("102", "Snow Ball", 12, 20);
        series.seriesList.add(model);

        // Act
        model.setSeriesAge(15);

        // Assert
        assertEquals(15, model.getSeriesAge(), "Age should be updated to 15");
    }

    @Test
    void testDeleteSeries() {
        // Arrange
        SeriesModel model = new SeriesModel("103", "Show X", 10, 12);
        series.seriesList.add(model);

        // Act
        boolean removed = series.seriesList.remove(model);

        // Assert
        assertTrue(removed, "Series should be removed");
        assertTrue(series.seriesList.isEmpty(), "Series list should now be empty");
    }

    @Test
    void testPrintReportWhenEmpty() {
        // Act
        boolean isEmpty = series.seriesList.isEmpty();

        // Assert
        assertTrue(isEmpty, "Report should show no series when list is empty");
    }

    @Test
    void testSeriesAgeRestrictionValid() {
        // Arrange
        String validAge = "12";
        String invalidAge = "25";
        String notNumber = "abc";

        // Act & Assert
        assertTrue(Series.SeriesAgeRestriction_AgeValid(validAge), "12 should be valid");
        assertFalse(Series.SeriesAgeRestriction_AgeValid(invalidAge), "25 should be invalid");
        assertFalse(Series.SeriesAgeRestriction_AgeValid(notNumber), "Non-numeric should be invalid");
    }
    
    @Test
    void testSeriesAgeRestrictionInvalid() {
        // Arrange
        String input = "abc";

        // Act
        boolean result = Series.SeriesAgeRestriction_AgeValid(input);

        // Assert
        assertFalse(result, "Non-numeric input should be invalid");
    }
}

