/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.restaurant;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class OrderSystemTest {

    public OrderSystemTest() {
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
     * Test of showMainMenu method, of class OrderSystem.
     */
    @Test
    public void testShowMainMenu() {
        String simulatedInput = "6\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

        OrderSystem instance = new OrderSystem();             //(Coding with John, 2022)
        instance.enableTestMode();
        instance.showMainMenu();

        assertTrue(true);

    }

    /**
     * Test of viewMenu method, of class OrderSystem.
     */
    @Test
    public void testViewMenu() {
        System.out.println("viewMenu");
        OrderSystem instance = new OrderSystem();
        instance.viewMenu();

    }

    /**
     * Test of orderFood method, of class OrderSystem.
     */
    @Test
    public void testOrderFood() {
        System.out.println("orderFood");
        String simulatedInput = "1\n1\n0\n";
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
        OrderSystem instance = new OrderSystem();
        instance.orderFood();
        assertEquals("Six Chicken Wings", instance.pastOrders[0]);         //(Coding with John, 2022)
        assertEquals(100, instance.pastPrices[0]);
        assertEquals(1, instance.orderCount);

    }

    /**
     * Test of reserveTable method, of class OrderSystem.
     */
    @Test
    public void testReserveTable() {
        System.out.println("reserveTable");
        OrderSystem instance = new OrderSystem();
        instance.reserveTableTest("Thabang T", "0123456789", "10/09/2025", "19:00", 4, "Indoor");

        if (instance.getHasReservation()) {//(Coding with John, 2022)
            System.out.println("Reservation successful for " + instance.reservationName + " on the " + instance.reservationDate + " at " + instance.reservationTime);
        } else {
            System.out.println("Reservation failed");
        }
    }

   
     /**
     * Test of makePayment method, of class OrderSystem.
     */
    @Test
    public void testMakePayment() {
        System.out.println("makePayment");
        OrderSystem instance = new OrderSystem();
        instance.makePayment();
    }

    /**
     * Test of showPastOrders method, of class OrderSystem.
     */
    @Test
    public void testShowPastOrders() {
        System.out.println("showPastOrders");
        OrderSystem instance = new OrderSystem();
        instance.showPastOrders();
        
    }

    /**
     * Test of getRewardsPoints method, of class OrderSystem.
     */
    @Test
    public void testGetRewardsPoints() {
        System.out.println("getRewardsPoints");
        OrderSystem instance = new OrderSystem();
        int expResult = 0;
        int result = instance.getRewardsPoints();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of showRewardsPoints method, of class OrderSystem.
     */
    @Test
    public void testShowRewardsPoints() {
        System.out.println("showRewardsPoints");
        OrderSystem instance = new OrderSystem();
        instance.showRewardsPoints();
       
    }

}
