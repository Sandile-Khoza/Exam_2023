/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2023.Question1;

/**
 *
 * @author lab_services_student
 */
public class EstateAgentApp {
    public static void main(String[] args) {
        // Estate agent names
        String[] agents = {"Joe Bloggs", "Jane Doe"};

        // Property sales for Jan, Feb, Mar
        double[][] sales = {
            {800000, 1500000, 2000000},  // Joe Bloggs
            {700000, 1200000, 1600000}   // Jane Doe
        };

        // Create object of EstateAgent
        EstateAgent ea = new EstateAgent();

        double[] totalSales = new double[agents.length];
        double[] commissions = new double[agents.length];

        System.out.println("Estate Agents Sales Report");
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-20s %-15s %-15s %-15s\n", "Estate Agent", "Jan", "Feb", "Mar");
        System.out.println("--------------------------------------------------------------");

        // Display monthly sales
        for (int i = 0; i < agents.length; i++) {
            System.out.printf("%-20s", agents[i]);
            for (int j = 0; j < sales[i].length; j++) {
                System.out.printf(" R%-13.2f", sales[i][j]);
            }
            System.out.println();

            // Calculate total sales and commission
            totalSales[i] = ea.EstateAgentSales(sales[i]);
            commissions[i] = totalSales[i] * 0.02;
        }

        System.out.println("\n--------------------------------------------------------------");
        // Display total sales and commission
        for (int i = 0; i < agents.length; i++) {
            System.out.printf("Total property sales for %s = R%.2f\n", agents[i], totalSales[i]);
            System.out.printf("Sales commission for %s = R%.2f\n\n", agents[i], commissions[i]);
        }

        // Determine top performing agent
        int topIndex = ea.TopEstateAgent(totalSales);
        System.out.println("Top Performing Estate Agent: " + agents[topIndex]);
    }
}
