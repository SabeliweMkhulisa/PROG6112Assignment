/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.restaurant;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
// Child class inherits Restaurant
public class OrderSystem extends Restaurant { //(Lee, 2019)

    Scanner input = new Scanner(System.in);
    String[] pastOrders = new String[20];
    int[] pastPrices = new int[20];
    int orderCount = 0;
    String[] paidOrders = new String[100];
    int[] paidPrices = new int[100];
    int paidCount = 0;
    int totalPaidToday = 0;
    private int rewardsPoints = 0;
    private boolean hasReservation = false;
    private boolean testMode = false; //(Coding with John, 2021)
    public String reservationName;
    public String reservationPhone;
    public String reservationDate;
    public String reservationTime;
    public int reservationGuests;
    public String reservationArea;

    public void enableTestMode() {
        this.testMode = true;
    }

    // Show Main Menu
    public void showMainMenu() {
        int choice = -1;
        while (choice != 6) {
            System.out.println("\n--- Welcome to crowned Ember Restaurant ---");
            System.out.println("1. View Menu & Order Food");
            System.out.println("2. Pay for Order");
            System.out.println("3. Reserve a Table (for expected food arrival)");
            System.out.println("4. View Rewards Points");
            System.out.println("5. View All Orders & Reservations");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    viewMenu();
                    orderFood();
                    break;
                case 2:
                    makePayment();
                    break;
                case 3:
                    reserveTable();
                    break;
                case 4:
                    showRewardsPoints();
                    break;
                case 5:
                    showPastOrders();
                    break;
                case 6:
                    System.out.println("Thank you for visiting Crowned Ember!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
                    break;
            }
            if (testMode) {
                break;
            }
        }
    }

    // Show Menu
    public void viewMenu() {
        System.out.println("\n--- Starters ---");
        for (int i = 0; i < starters.length; i++) {
            System.out.println((i + 1) + ". " + starters[i] + " - R" + starterPrices[i]);
        }

        System.out.println("\n--- Mains ---");
        for (int i = 0; i < mains.length; i++) {
            System.out.println((i + 1) + ". " + mains[i] + " - R" + mainPrices[i]);
        }

        System.out.println("\n--- Drinks ---");
        for (int i = 0; i < drinks.length; i++) {
            System.out.println((i + 1) + ". " + drinks[i] + " - R" + drinkPrices[i]);
        }
    }
    // Test-friendly version

    public void reserveTableTest(String name, String phone, String date, String time, int guests, String area) {
        this.reservationName = name;
        this.reservationPhone = phone;
        this.reservationDate = date;
        this.reservationTime = time;
        this.reservationGuests = guests;
        this.reservationArea = area;
        this.hasReservation = true; // mark reservation as active
    }

    // Order Food
    public void orderFood() {
        int category = -1;

        while (category != 0) {
            System.out.println("\nChoose category:");
            System.out.println("1. Starters");
            System.out.println("2. Mains");
            System.out.println("3. Drinks");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            category = input.nextInt();

            if (category == 1) {

                for (int i = 0; i < starters.length; i++) {
                    System.out.println((i + 1) + ". " + starters[i] + " - R" + starterPrices[i]);
                }
                System.out.print("Choose item (0 to go back): ");
                int choice = input.nextInt();
                if (choice > 0 && choice <= starters.length) {
                    pastOrders[orderCount] = starters[choice - 1];
                    pastPrices[orderCount] = starterPrices[choice - 1];
                    orderCount++;
                    System.out.println(starters[choice - 1] + " added to order.");
                }
            } else if (category == 2) {
                for (int i = 0; i < mains.length; i++) {
                    System.out.println((i + 1) + ". " + mains[i] + " - R" + mainPrices[i]);
                }
                System.out.print("Choose item (0 to go back): ");
                int choice = input.nextInt();
                if (choice > 0 && choice <= mains.length) {
                    pastOrders[orderCount] = mains[choice - 1];
                    pastPrices[orderCount] = mainPrices[choice - 1];
                    orderCount++;
                    System.out.println(mains[choice - 1] + " added to order.");
                }
            } else if (category == 3) {
                for (int i = 0; i < drinks.length; i++) {
                    System.out.println((i + 1) + ". " + drinks[i] + " - R" + drinkPrices[i]);
                }
                System.out.print("Choose item (0 to go back): ");
                int choice = input.nextInt();
                if (choice > 0 && choice <= drinks.length) {
                    pastOrders[orderCount] = drinks[choice - 1];
                    pastPrices[orderCount] = drinkPrices[choice - 1];
                    orderCount++;
                    System.out.println(drinks[choice - 1] + " added to order.");
                }
            }
        }
    }

    // Reserve Table with Name, Phone, and SMS confirmation
    public void reserveTable() {
        input.nextLine();

        System.out.println("\n--- Table Reservation ---");

        // user details...
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        String phone = "";
        while (true) {
            System.out.print("Enter your phone number (digits only): ");
            phone = input.nextLine().trim();
            if (phone.matches("\\d{10}")) {
                break;
            } else {
                System.out.println("Invalid phone number. Enter exactly 10 digits.");
            }
        }

        System.out.print("Enter date (dd/mm/yyyy): ");
        String date = input.nextLine();

        System.out.print("Enter time (e.g. 19:00): ");
        String time = input.nextLine();

        System.out.print("Number of guests: ");
        int guests = input.nextInt();
        input.nextLine();

        System.out.print("Sitting preference (Indoor/Outdoor): ");
        String sitting = input.nextLine();

        // Reservation flag ON
        hasReservation = true;

        // Reservation summary
        System.out.println("\nTable reserved successfully!");
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Date: " + date + " at " + time);
        System.out.println("Guests: " + guests + " (" + sitting + ")");
        System.out.println("Reservation fee: R" + tableReservationFee);

        // Simulated SMS
        System.out.println("\nSending SMS to " + phone + "...");
        System.out.println("Hello " + name + ", your table for " + guests
                + " guests on " + date + " at " + time + " has been reserved. Thank you!");
    }
    // Getter for testing purposes

    public boolean hasReservation() {  //Telusko, 2023
        return hasReservation;
    }

    // Getter for rewards
    public int getRewardsPoints() {
        return rewardsPoints;
    }

// Setter for rewards
    private void setRewardsPoints(int points) {
        this.rewardsPoints = points;
    }

// Add rewards points after a payment
    private void addRewardsPoints(int amountSpent) {
        int pointsEarned = amountSpent / 100; // 1 point per R100 spent
        setRewardsPoints(getRewardsPoints() + pointsEarned);
        System.out.println("You earned " + pointsEarned + " reward points!");
    }

// Show rewards to user
    public void showRewardsPoints() {
        System.out.println("Your rewards points balance: " + getRewardsPoints());

    }

    public void makePayment() {
        if (orderCount == 0 && !hasReservation) {
            System.out.println("\nNo orders or reservations to pay for.");
            return;
        }

        int total = 0;
        System.out.println("\n--- Your Bill ---");
        for (int i = 0; i < orderCount; i++) {
            System.out.printf("%d. %s - R%d%n", i + 1, pastOrders[i], pastPrices[i]);
            total += pastPrices[i];

            // archive
            paidOrders[paidCount] = pastOrders[i];
            paidPrices[paidCount] = pastPrices[i];
            paidCount++;
        }

        // Add reservation fee ONLY if reservation was made
        if (hasReservation) {
            total += tableReservationFee;
            System.out.println("Reservation Fee: R" + tableReservationFee);
        }

        totalPaidToday += total;

        System.out.println("Total: R" + total);

        // Payment validation 
        input.nextLine();
        String cardNumber = "";
        while (true) {
            System.out.print("Enter 16-digit card number: ");
            cardNumber = input.nextLine().trim();
            if (cardNumber.matches("\\d{16}")) {
                break;
            } else {
                System.out.println("Invalid card number. Please enter exactly 16 digits.");
            }
        }

        String cvv = "";
        while (true) {
            System.out.print("Enter 3-digit CVV: ");
            cvv = input.nextLine().trim();
            if (cvv.matches("\\d{3}")) {
                break;
            } else {
                System.out.println("Invalid CVV. Please enter exactly 3 digits.");
            }
        }

        String expiry = "";
        while (true) {
            System.out.print("Enter expiry date (MM/YY): ");
            expiry = input.nextLine().trim();
            if (expiry.matches("(0[1-9]|1[0-2])/\\d{2}")) {
                break;
            } else {
                System.out.println("Invalid expiry date. Please use MM/YY format.");
            }
        }

        System.out.println("Payment of R" + total + " Successful!");

        // Add rewards after payment
        addRewardsPoints(total);

        // Reset current session
        orderCount = 0;
        hasReservation = false; // reset reservation after payment
    }

    public void showPastOrders() {
        System.out.println("\n--- Past Paid Orders ---");
        if (paidCount == 0) {
            System.out.println("No orders have been paid yet today.");
        } else {
            // Table header
            System.out.printf("%-5s %-30s %10s%n", "No.", "Item", "Price(R)");
            System.out.println("-------------------------------------------------");

            // Table rows
            for (int i = 0; i < paidCount; i++) {
                System.out.printf("%-5d %-30s %10d%n", i + 1, paidOrders[i], paidPrices[i]);
            }

            System.out.println("-------------------------------------------------");
            System.out.printf("%-35s %10d%n", "Total Paid Today:", totalPaidToday);
        }
    }

    public boolean getHasReservation() {
        return hasReservation;
    }

    public void setHasReservation(boolean value) {
        hasReservation = value;
    }
}
