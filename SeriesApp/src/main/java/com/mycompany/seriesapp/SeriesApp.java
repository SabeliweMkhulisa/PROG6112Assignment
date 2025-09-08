/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.seriesapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Series app = new Series(); // Create an instance of the Series class

        while (true) {
            System.out.println("\nLATEST SERIES - 2025");
            System.out.println("*************************************************");
            System.out.print("Enter (1) to start menu or any other key to exit: ");
            String start = input.nextLine();
            for (int i = 0; i < start.length(); i++) {
                if (!start.equals("1")) {
                    break;
                }

                while (true) {
                    System.out.println("\nPlease select one of the following menu items:");
                    System.out.println("(1) Capture a new series");
                    System.out.println("(2) Search for a series");
                    System.out.println("(3) Update a series");
                    System.out.println("(4) Delete a series");
                    System.out.println("(5) Print series report");
                    System.out.println("(6) Exit Application");

                    String choice = input.nextLine();
                    if (choice.equals("1")) {
                        app.captureSeries();
                    } else if (choice.equals("2")) {
                        app.searchSeries();
                    } else if (choice.equals("3")) {
                        app.updateSeries();
                    } else if (choice.equals("4")) {
                        app.deleteSeries();
                    } else if (choice.equals("5")) {
                        app.seriesReport();
                    } else if (choice.equals("6")) {
                        app.ExitSeriesApplication();
                    } else {
                        System.out.println("Invalid choice.");
                    }

                    System.out.print("\nEnter (1) for menu or any other key to exit: ");
                    if (!input.nextLine().equals("1")) {
                        break;
                    }
                }
            }
            System.out.println("App closed.");
        }
    }
}
