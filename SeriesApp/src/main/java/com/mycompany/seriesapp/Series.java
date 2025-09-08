/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesapp;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Series {

    Scanner input = new Scanner(System.in);
    ArrayList<SeriesModel> seriesList = new ArrayList<>();//(Coding with John, 2021)

    // Default constructor (so we can call methods without passing values)
    public Series() {
    }

    // Check if a string is a number
    public boolean isNumeric(String str) {
        if (str == null || str.equals("")) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // 1. Capture new series
    public void captureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("************************");
        System.out.print("Enter series ID: ");
        String id = input.nextLine();

        System.out.print("Enter series name: ");
        String name = input.nextLine();

        int age = 0;
        while (true) {
            System.out.print("Enter age restriction (2–18): ");
            String ageInput = input.nextLine();
            if (isNumeric(ageInput)) {
                age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) {
                    break;
                } else {
                    System.out.println("Age must be between 2 and 18.");
                }
            } else {
                System.out.println("Numbers only.");
            }
        }

        int episodes = 0;
        while (true) {
            System.out.print("Enter number of episodes: ");
            String epInput = input.nextLine();
            if (isNumeric(epInput)) {
                episodes = Integer.parseInt(epInput);
                break;
            } else {
                System.out.println("Numbers only.");
            }
        }

        // Save the new series
        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
        System.out.println("Series added successfully!");
    }
//test purposes
    public void CaptureSeriesTest(String id, String name, int age, int episodes) {

        SeriesModel s = new SeriesModel(id, name, age, episodes);
        seriesList.add(s);
    }

    // 2. Search series
    public void searchSeries() {
        System.out.println("--------------------------------");
        System.out.print("Enter series ID to search: ");
        String id = input.nextLine();
        System.out.println("----------------------------------");
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.println("SERIES ID: " + seriesList.get(i).seriesId);
                System.out.println(" SERIES NAME: " + seriesList.get(i).seriesName);
                System.out.println(" SERIES AGE: " + seriesList.get(i).seriesAge);
                System.out.println(" SERIES NUMBER OF EPISODES: " + seriesList.get(i).numberOfEpisodes);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Series with series ID : " + id + " not found.");
        }
        System.out.println("--------------------------------------------");
    }
// Search for a series by ID

    public SeriesModel searchSeriesTest(String id) {
        // Loop through each series in the list
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel currentSeries = seriesList.get(i);

            // Check if the ID matches
            if (currentSeries.seriesId.equals(id)) {
                return currentSeries; // found it!
            }
        }

        // If no series with that ID was found, return null
        return null;
    }

    // 3. Update series
    public void updateSeries() {
        System.out.print("Enter the series ID to update: ");
        String id = input.nextLine();
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.print("Enter the new series name: ");
                seriesList.get(i).seriesName = input.nextLine();

                int age = 0;
                while (true) {
                    System.out.print("Enter the age restriction (2–18): ");
                    String ageInput = input.nextLine();
                    if (isNumeric(ageInput)) {
                        age = Integer.parseInt(ageInput);
                        if (age >= 2 && age <= 18) {
                            break;
                        } else {
                            System.out.println("Age must be between 2 and 18.");
                        }
                    } else {
                        System.out.println("Numbers only.");
                    }
                }
                seriesList.get(i).seriesAge = age;

                int episodes = 0;
                while (true) {
                    System.out.print("Enter the number of episodes: ");
                    String epInput = input.nextLine();
                    if (isNumeric(epInput)) {
                        episodes = Integer.parseInt(epInput);
                        break;
                    } else {
                        System.out.println("Numbers only.");
                    }
                }
                seriesList.get(i).numberOfEpisodes = episodes;

                System.out.println("Series updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Series not found.");
        }
    }
    // Update series by ID (for unit testing)

    public boolean updateSeriesTest(String id, String newName, int newAge, int newEpisodes) {
        // Loop through the list to find the series
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel currentSeries = seriesList.get(i);

            if (currentSeries.seriesId.equals(id)) {
                // Update the fields
                currentSeries.seriesName = newName;
                currentSeries.seriesAge = newAge;
                currentSeries.numberOfEpisodes = newEpisodes;
                return true; // update successful
            }
        }

        return false; // series not found
    }

    // 4. Delete series
    public void deleteSeries() {
        System.out.print("Enter series ID to delete: ");
        String id = input.nextLine();
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                System.out.print("are you sure you want to delete series " + id + "from the system ? Yes (y) to delete");
                String confirm = input.nextLine();
                System.out.println("------------------------------------------------------");
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series with series "+ id + " WAS deleted! ");
                } else {
                    System.out.println("Delete cancelled.");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Series not found.");
        }
    }

    // 5. Report
    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        System.out.println("--------------------------------------");
        for (int i = 0; i < seriesList.size(); i++) {
            System.out.println("Series " + (i + 1));
            System.out.println("-------------------------------------");
            System.out.println("ID: " + seriesList.get(i).seriesId);
            System.out.println("Name: " + seriesList.get(i).seriesName);
            System.out.println("Age: " + seriesList.get(i).seriesAge);
            System.out.println("Episodes: " + seriesList.get(i).numberOfEpisodes);
            System.out.println("-------------------------");
        }
    }

    // 6. Exit
    public boolean ExitSeriesApplication() {
    System.out.println("Exiting the Series Application...");
    // return true instead of exiting
    return true;
    }

//Tests
// Test-friendly delete method
    public boolean deleteSeriesTest(String id) {
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).seriesId.equals(id)) {
                seriesList.remove(i);
                return true; // deleted successfully
            }
        }
        return false; // not found
    }
// Test-friendly report method

    public String seriesReportTest() {
        if (seriesList.isEmpty()) {
            return "No series available.";
        }

        StringBuilder sb = new StringBuilder("Series Report:\n");
        for (SeriesModel s : seriesList) {
            sb.append("ID: ").append(s.seriesId)
                    .append(", Name: ").append(s.seriesName)
                    .append(", Age Restriction: ").append(s.seriesAge)
                    .append(", Episodes: ").append(s.numberOfEpisodes)
                    .append("\n");
        }
        return sb.toString();
    
}

    
    }


