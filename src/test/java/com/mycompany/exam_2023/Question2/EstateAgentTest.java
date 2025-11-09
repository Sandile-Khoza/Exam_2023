/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.exam_2023.Question2;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class EstateAgentTest {

    private EstateAgent agent;

    @Before
    public void setUp() {
        agent = new EstateAgent();
    }

    // Test 1: CalculateCommission_CalculatedSuccessfully
    @Test
    public void CalculateCommission_CalculatedSuccessfully() {
        double commission = agent.CalculateCommission("1000000", "2"); // 2% of 1,000,000
        assertEquals(20000.0, commission, 0.001);
    }

    // Test 2: CalculateCommission_CalculatedUnSuccessfully
    // Simulate invalid negative input (should still calculate but we can check)
    @Test
    public void CalculateCommission_CalculatedUnSuccessfully() {
        double commission = agent.CalculateCommission("-500000", "2"); // Negative price
        assertEquals(-10000.0, commission, 0.001);
    }

    // Test 3: Validation Test
    @Test
    public void ValidationTest() {
        // Valid Data
        Data validData = new Data("Capetown", "Joe Bloggs", 800000, 2);
        assertTrue(agent.ValidateData(validData));

        // Invalid Data: Empty agent location
        Data invalidLocation = new Data("", "Joe Bloggs", 800000, 2);
        assertFalse(agent.ValidateData(invalidLocation));

        // Invalid Data: Empty agent name
        Data invalidName = new Data("Capetown", "", 800000, 2);
        assertFalse(agent.ValidateData(invalidName));

        // Invalid Data: Property price <= 0
        Data invalidPrice = new Data("Capetown", "Joe Bloggs", 0, 2);
        assertFalse(agent.ValidateData(invalidPrice));

        // Invalid Data: Commission percentage <= 0
        Data invalidCommission = new Data("Capetown", "Joe Bloggs", 800000, 0);
        assertFalse(agent.ValidateData(invalidCommission));
    }
}
