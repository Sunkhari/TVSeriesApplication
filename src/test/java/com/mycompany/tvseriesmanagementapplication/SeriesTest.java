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
    
    public SeriesTest() {
    }

    private Series seriesManager;

    @BeforeEach
    void setUp() {
        seriesManager = new Series();
    }

    // ----------------- Test CaptureSeries -----------------
    @Test
    void testCaptureSeries() {
        // Arrange
        SeriesModel series = new SeriesModel("S01", "Breaking Bad", 16, 62);

        // Act
        seriesManager.captureSeries(series);

        // Assert
        Optional<SeriesModel> result = seriesManager.searchSeries("S01");
        assertTrue(result.isPresent());
        assertEquals("Breaking Bad", result.get().getSeriesName());
        assertEquals(16, result.get().getSeriesAge());
        assertEquals(62, result.get().getNumberOfEpisodes());
    }

    // ----------------- Test SearchSeries -----------------
    @Test
    void testSearchSeries() {
        // Arrange
        seriesManager.captureSeries(new SeriesModel("S02", "The Woman King", 18, 30));

        // Act
        Optional<SeriesModel> result = seriesManager.searchSeries("S02");

        // Assert
        assertTrue(result.isPresent());
        assertEquals("The Woman King", result.get().getSeriesName());
    }

    // ----------------- Test SearchSeries Not Found -----------------
    @Test
    void testSearchSeriesNotFound() {
        // Act
        Optional<SeriesModel> result = seriesManager.searchSeries("S99");

        // Assert
        assertFalse(result.isPresent());
    }

    // ----------------- Test UpdateSeries -----------------
    @Test
    void testUpdateSeries() {
        // Arrange
        seriesManager.captureSeries(new SeriesModel("S03", "Old Name", 12, 10));

        // Act
        boolean updated = seriesManager.updateSeries("S03", "New Name", "15", "20");

        // Assert
        assertTrue(updated);
        Optional<SeriesModel> result = seriesManager.searchSeries("S03");
        assertEquals("New Name", result.get().getSeriesName());
        assertEquals(15, result.get().getSeriesAge());
        assertEquals(20, result.get().getNumberOfEpisodes());
    }

    // ----------------- Test UpdateSeries Not Found -----------------
    @Test
    void testUpdateSeriesNotFound() {
        // Act
        boolean updated = seriesManager.updateSeries("S99", "Name", "12", "10");

        // Assert
        assertFalse(updated);
    }

    // ----------------- Test DeleteSeries -----------------
    @Test
    void testDeleteSeries() {
        // Arrange
        seriesManager.captureSeries(new SeriesModel("S04", "Delete Me", 14, 5));

        // Act
        boolean deleted = seriesManager.deleteSeries("S04");

        // Assert
        assertTrue(deleted);
        assertFalse(seriesManager.searchSeries("S04").isPresent());
    }

    // ----------------- Test DeleteSeries Not Found -----------------
    @Test
    void testDeleteSeriesNotFound() {
        // Act
        boolean deleted = seriesManager.deleteSeries("S99");

        // Assert
        assertFalse(deleted);
    }

    // ----------------- Test Series Report -----------------
    @Test
    void testSeriesReport() {
        // Arrange
        seriesManager.captureSeries(new SeriesModel("S05", "Report Series", 10, 12));

        // Act
        String report = seriesManager.seriesReport();

        // Assert
        assertTrue(report.contains("S05"));
        assertTrue(report.contains("Report Series"));
        assertTrue(report.contains("10"));
        assertTrue(report.contains("12"));
    }

    // ----------------- Test Series Report Empty -----------------
    @Test
    void testSeriesReportEmpty() {
        // Act
        String report = seriesManager.seriesReport();

        // Assert
        assertEquals("No series available.", report);
    }

    // ----------------- Test Age Validation -----------------
    @Test
    void testSeriesAgeRestriction_AgeValid() {
        // Valid
        assertTrue(Series.SeriesAgeRestriction_AgeValid("19"));
        assertTrue(Series.SeriesAgeRestriction_AgeValid("30"));
        assertTrue(Series.SeriesAgeRestriction_AgeValid("18"));
    }
        // Invalid
        @Test
        void  testSeriesAgeRestriction_AgeInValid() {             
        assertFalse(Series.SeriesAgeRestriction_AgeInValid("1"));
        assertFalse(Series.SeriesAgeRestriction_AgeInValid("16"));
        assertFalse(Series.SeriesAgeRestriction_AgeInValid("15"));
        }
}

