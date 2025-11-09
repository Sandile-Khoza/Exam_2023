/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2023.Question2;

/**
 *
 * @author lab_services_student
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EstateAgentGUI extends JFrame {

    private JComboBox<String> cbLocation;
    private JTextField tfName, tfPrice, tfCommission;
    private JTextArea taReport;
    private EstateAgent agent;

    public EstateAgentGUI() {
        setTitle("Estate Agent Report");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Using absolute positioning

        agent = new EstateAgent();

        // Agent Location
        JLabel lblLocation = new JLabel("Agent Location:");
        lblLocation.setBounds(20, 20, 120, 25);
        add(lblLocation);

        cbLocation = new JComboBox<>(new String[]{"Capetown", "Durban", "Pretoria"});
        cbLocation.setBounds(160, 20, 150, 25);
        add(cbLocation);

        // Property Price
        JLabel lblPrice = new JLabel("Property Price:");
        lblPrice.setBounds(20, 60, 120, 25);
        add(lblPrice);

        tfPrice = new JTextField();
        tfPrice.setBounds(160, 60, 150, 25);
        add(tfPrice);

        // Commission Percentage
        JLabel lblCommission = new JLabel("Commission %:");
        lblCommission.setBounds(20, 100, 120, 25);
        add(lblCommission);

        tfCommission = new JTextField();
        tfCommission.setBounds(160, 100, 150, 25);
        add(tfCommission);

        // Estate Agent Report Label
        JLabel lblReport = new JLabel("Estate Agent Report:");
        lblReport.setBounds(20, 140, 150, 25);
        add(lblReport);

        // Text Area for report
        taReport = new JTextArea();
        taReport.setBounds(20, 170, 440, 150);
        taReport.setEditable(false);
        add(taReport);

        // Menu
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem processItem = new JMenuItem("Process Report");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem clearItem = new JMenuItem("Clear");
        toolsMenu.add(processItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);
        menuBar.add(toolsMenu);

        // Action Listeners
        exitItem.addActionListener(e -> System.exit(0));

        clearItem.addActionListener(e -> {
            tfPrice.setText("");
            tfCommission.setText("");
            cbLocation.setSelectedIndex(0);
            taReport.setText("");
        });

        processItem.addActionListener(e -> processReport());

        saveItem.addActionListener(e -> JOptionPane.showMessageDialog(this, "Report saved successfully!"));

        setVisible(true);
    }

    private void processReport() {
        try {
            String location = cbLocation.getSelectedItem().toString();
            double price = Double.parseDouble(tfPrice.getText());
            double commissionPercent = Double.parseDouble(tfCommission.getText());

            Data data = new Data(location, "Agent", price, commissionPercent);

            if (!agent.ValidateData(data)) {
                JOptionPane.showMessageDialog(this, "Invalid data. Please check all inputs.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double commission = agent.CalculateCommission(String.valueOf(price), String.valueOf(commissionPercent));

            taReport.setText("Estate Agent Report:\n");
            taReport.append("-------------------------------\n");
            taReport.append("Agent Location: " + location + "\n");
            taReport.append("Property Price: R" + price + "\n");
            taReport.append("Commission Percentage: " + commissionPercent + "%\n");
            taReport.append("Commission Earned: R" + commission + "\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for price and commission.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
