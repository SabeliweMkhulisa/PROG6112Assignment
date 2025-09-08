/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.seriesapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesTest {

    public SeriesTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of isNumeric method, of class Series.
     */
    @Test
    public void testIsNumeric() {
        System.out.println("isNumeric");
        String str = "";
        Series instance = new Series();
        boolean expResult = false;
        boolean result = instance.isNumeric(str);
        assertEquals(expResult, result);

    }

    /**
     * Test of captureSeries method, of class Series.
     */
    @Test
    public void testCaptureSeries() {
        System.out.println("captureSeries");

        Series instance = new Series();
        instance.CaptureSeriesTest("101", "Breaking Bad", 18, 62);
        assertEquals(1, instance.seriesList.size());
        SeriesModel result = instance.seriesList.get(0);
        // Verify all fields
        assertEquals("101", result.seriesId); //(Coding with John, 2022)
        assertEquals("Breaking Bad", result.seriesName);
        assertEquals(18, result.seriesAge);
        assertEquals(62, result.numberOfEpisodes);
        System.out.println("captureSeries test passed!");
    }

    /**
     * Test of testSearchSeries_SeriesNotFound method, of class Series.
     */
    @Test
    public void testSearchSeries_SeriesNotFound() {
        Series instance = new Series();
        SeriesModel result = instance.searchSeriesTest("999");
        assertNull(result);
    }

    /**
     * Test of testSearchSeries method, of class Series.
     */

    @Test
    public void testSearchSeries() {
        System.out.println("searchSeries");
        Series instance = new Series();

        // Add sample series
        instance.CaptureSeriesTest("101", "Breaking Bad", 18, 62);
        instance.CaptureSeriesTest("102", "Stranger Things", 16, 34);

        // Search for a series
        SeriesModel result = instance.searchSeriesTest("102");
        assertNotNull(result);                                   //(Coding with John, 2022)
        assertEquals("102", result.seriesId);
        assertEquals("Stranger Things", result.seriesName);
        assertEquals(16, result.seriesAge);
        assertEquals(34, result.numberOfEpisodes);
    }

    /**
     * Test of updateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("updateSeries");
        Series instance = new Series();

        // Add sample series
        instance.CaptureSeriesTest("101", "Breaking Bad", 18, 62);

        // Update the series
        boolean updated = instance.updateSeriesTest("101", "Better Call Saul", 16, 50);

        // Verify update was successful
        assertTrue(updated);

        SeriesModel result = instance.searchSeriesTest("101");
        assertEquals("Better Call Saul", result.seriesName);
        assertEquals(16, result.seriesAge);
        assertEquals(50, result.numberOfEpisodes);
        System.out.println("Series updated successfully");

    }

    @Test
    public void testUpdateSeries_SeriesNotFound() {
        Series instance = new Series();
        boolean updated = instance.updateSeriesTest("999", "X", 10, 5);
        assertFalse(updated);
        System.out.println("Series to update not found");
    }

    /**
     * Test of deleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("deleteSeries");
        Series instance = new Series();
        // Add a series first
        instance.CaptureSeriesTest("101", "Breaking Bad", 18, 62);
        boolean deleted = instance.deleteSeriesTest("101");

        // Check that delete returned true
        assertTrue(deleted);
        assertEquals(0, instance.seriesList.size());                //(Coding with John, 2022)
        System.out.println("Series deleted successfully");

    }

    @Test
    public void testDeleteSeries_SeriesNotFound() {
        Series instance = new Series();
        boolean deleted = instance.deleteSeriesTest("999");
        assertFalse(deleted);
        System.out.println("Series not found"); 

    }

    @Test
    public void testSeriesAgeRestriction_AgeValid() {
        Series instance = new Series();
        instance.CaptureSeriesTest("101", "Breaking Bad", 10, 20);
        SeriesModel result = instance.searchSeriesTest("101");
        assertTrue(result.seriesAge >= 2 && result.seriesAge <= 18);
    }

    @Test
    public void testSeriesAgeRestriction_SeriesInValid() {
        Series instance = new Series();
        instance.CaptureSeriesTest("101", "Invalid Show", 25, 12);
        SeriesModel result = instance.searchSeriesTest("101");
        assertFalse(result.seriesAge >= 2 && result.seriesAge <= 18);
    }

    @Test
    public void testSeriesReportEmpty() {
        Series instance = new Series();
        String report = instance.seriesReportTest();
        assertEquals("No series available.", report);
    }

    /**
     * Test of seriesReport method, of class Series.
     */
    @Test
    public void testSeriesReportNotEmpty() {
        System.out.println("seriesReport");
        Series instance = new Series();
        instance.CaptureSeriesTest("101", "Breaking Bad", 18, 62);
        String report = instance.seriesReportTest();
        assertTrue(report.contains("Breaking Bad"));
    }

    /**
     * Test of ExitSeriesApplication method, of class Series.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("ExitSeriesApplication");
        Series instance = new Series();
        instance.ExitSeriesApplication();

    }

}
