/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2023.Question1;

/**
 *
 * @author lab_services_student
 */
public class EstateAgent implements IEstateAgent {

    // Method to calculate total sales for one agent
    @Override
    public double EstateAgentSales(double[] propertySales) {
        double total = 0;
        for (double sale : propertySales) {
            total += sale;
        }
        return total;
    }

    // Method to determine top performing estate agent
    @Override
    public int TopEstateAgent(double[] totalSales) {
        int topAgentIndex = 0;
        double max = totalSales[0];
        for (int i = 1; i < totalSales.length; i++) {
            if (totalSales[i] > max) {
                max = totalSales[i];
                topAgentIndex = i;
            }
        }
        return topAgentIndex;
    }
}
