package org.example;

import business.Employee;
import data.DataManager;
import presentation.controller.MainController;
import presentation.view.MainFrame;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(()->{

            List<Employee> employees = DataManager.loadEmployees();

            MainFrame mainFrame = new MainFrame(employees);
            MainController mainController = new MainController(mainFrame,employees);
            mainFrame.setVisible(true);
            mainFrame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    DataManager.saveEmployees(mainController.getEmployees());
                    System.out.println("Exiting application");
                    System.exit(0);
                }
            });
        });
    }
}

