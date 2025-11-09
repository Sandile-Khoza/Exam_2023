/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.exam_2023.Question1;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EstateAgentTest {

    private EstateAgent ea;
    private double[][] sales;
    private String[] agents;

    @Before
    public void setUp() {
        ea = new EstateAgent();
        agents = new String[]{"Joe Bloggs", "Jane Doe"};
        sales = new double[][]{
            {800000, 1500000, 2000000},  // Joe Bloggs
            {700000, 1200000, 1600000}   // Jane Doe
        };
    }

    // Test for calculating total sales
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        double totalJoe = ea.EstateAgentSales(sales[0]);
        double totalJane = ea.EstateAgentSales(sales[1]);

        assertEquals(4300000.0, totalJoe, 0.001);
        assertEquals(3500000.0, totalJane, 0.001);
    }

    // Test for calculating commission (2% of total sales)
    @Test
    public void CalculateTotalCommission_ReturnsCommission() {
        double totalJoe = ea.EstateAgentSales(sales[0]);
        double totalJane = ea.EstateAgentSales(sales[1]);

        double commissionJoe = totalJoe * 0.02;
        double commissionJane = totalJane * 0.02;

        assertEquals(86000.0, commissionJoe, 0.001);
        assertEquals(70000.0, commissionJane, 0.001);
    }

    // Test for identifying top performing agent
    @Test
    public void TopAgent_ReturnsTopPosition() {
        double[] totalSales = new double[agents.length];
        totalSales[0] = ea.EstateAgentSales(sales[0]);
        totalSales[1] = ea.EstateAgentSales(sales[1]);

        int topIndex = ea.TopEstateAgent(totalSales);
        assertEquals(0, topIndex); // Joe Bloggs is top agent (index 0)
    }
}
