/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2023.Question2;

/**
 *
 * @author lab_services_student
 */
public class EstateAgent implements IEstateAgent {

    @Override
    public double CalculateCommission(String propertyPrice, String agentCommission) {
        double price = Double.parseDouble(propertyPrice);
        double commissionPercent = Double.parseDouble(agentCommission);
        return price * (commissionPercent / 100.0);
    }

    @Override
    public boolean ValidateData(Data dataToValidate) {
        if (dataToValidate.getAgentLocation() == null || dataToValidate.getAgentLocation().isEmpty()) return false;
        if (dataToValidate.getAgentName() == null || dataToValidate.getAgentName().isEmpty()) return false;
        if (dataToValidate.getPropertyPrice() <= 0) return false;
        if (dataToValidate.getCommissionPercentage() <= 0) return false;
        return true;
    }
}
