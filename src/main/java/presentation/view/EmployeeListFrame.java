package presentation.view;

import business.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeListFrame extends JFrame {
    private JTable employeeTable;
    private DefaultTableModel tableModel;

    public EmployeeListFrame(List<Employee> employees) {
        setTitle("Employee List");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columnNames = {"ID", "Name"};
        tableModel = new DefaultTableModel(columnNames, 0);
        employeeTable = new JTable(tableModel);

        for (Employee employee : employees) {
            tableModel.addRow(new Object[]{employee.getId(), employee.getName()});
        }

        add(new JScrollPane(employeeTable), BorderLayout.CENTER);
    }
}