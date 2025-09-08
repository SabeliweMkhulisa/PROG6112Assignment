/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.restaurant;


/**
 *
 * @author RC_Student_lab
 */

// Main class
public class Restaurant {

    // Arrays for menu items
    String[] starters = {
        "Six Chicken Wings",
        "Trio of Oysters", //(Coding with John, 2021)
        "Grilled Halloumi"
    };
    int[] starterPrices = {100, 150, 95};

    String[] mains = {
        "Chicken Pasta",
        "Seafood Pasta",
        "Lamb Shank",
        "Ember Mediterranean Salad",
        "Burger with Chips"
    };
    int[] mainPrices = {170, 200, 350, 95, 110};

    String[] drinks = {
        "Still Water",
        "Cocktails",
        "Juice",
        "Coca Cola"
    };
    int[] drinkPrices = {20, 90, 35, 30};

    int tableReservationFee = 400;

    public static void main(String[] args) {
        OrderSystem system = new OrderSystem();  // create object of child class
        system.showMainMenu(); 
    }
}

