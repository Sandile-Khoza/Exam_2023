/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2023.Question1;

/**
 *
 * @author lab_services_student
 */
public interface IEstateAgent {
    // Method to calculate total sales for one agent
    double EstateAgentSales(double[] propertySales);

    // Method to determine the top performing agent (returns index)
    int TopEstateAgent(double[] totalSales);
}
