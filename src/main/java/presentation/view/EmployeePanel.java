package presentation.view;

import business.Employee;
import presentation.model.EmployeeTableModel;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeePanel extends JPanel {
    private JTable employeeTable;
    private EmployeeTableModel tableModel;

    private JTextField nameField;
    private JTextField idField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton viewTaskButton;

    public EmployeePanel(List<Employee> employees) {
        setLayout(new BorderLayout());
        setBackground(Color.white);

        tableModel = new EmployeeTableModel(employees);
        employeeTable = new JTable(tableModel);

        //stil pentru tabel
        employeeTable.setFillsViewportHeight(true);
        employeeTable.setRowHeight(25);
        employeeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        employeeTable.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(employeeTable);

        JPanel formPanel=createFormPanel();

        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.EAST);


        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    //o metoda care creeaza formPanel ul cu GridBagLayout
    private JPanel createFormPanel(){
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.white);
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont=new Font("Arial", Font.BOLD, 14);
        Font fieldFont=new Font("Arial", Font.PLAIN, 14);

        c.gridx=0;
        c.gridy=0;
        JLabel idLabel = new JLabel("ID:");
        idLabel.setFont(labelFont);
        formPanel.add(idLabel, c);

        c.gridx=1;
        idField=new JTextField(15);
        idField.setFont(fieldFont);
        idField.setPreferredSize(new Dimension(150, 30));
        formPanel.add(idField, c);

        c.gridx=0;
        c.gridy=1;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        formPanel.add(nameLabel, c);

        c.gridx=1;
        nameField=new JTextField(15);
        nameField.setFont(fieldFont);
        nameField.setPreferredSize(new Dimension(150, 30));
        formPanel.add(nameField, c);

        c.gridx=0;
        c.gridy=2;
        addButton=new JButton("Add Employee");
        styleButton(addButton, new Color(76,175,80));
        formPanel.add(addButton, c);

        c.gridx=1;
        deleteButton=new JButton("Delete Employee");
        styleButton(deleteButton, new Color(244,67,54));
        formPanel.add(deleteButton, c);

        c.gridx=0;
        c.gridy=3;
        c.gridwidth=2;
        viewTaskButton=new JButton("View Tasks");
        styleButton(viewTaskButton, new Color(33,150,243));
        formPanel.add(viewTaskButton, c);

        formPanel.setBorder(BorderFactory.createTitledBorder("Employee Form"));

        return formPanel;

    }

    private void styleButton(JButton button, Color color){
        button.setFocusPainted(false);
        button.setBackground(color);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(150, 40));
        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
    }

    public JButton getViewTaskButton() {
        return viewTaskButton;
    }

    public JTable getEmployeeTable() {
        return employeeTable;
    }

    public EmployeeTableModel getTableModel() {
        return tableModel;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getIdField() {
        return idField;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }
}
