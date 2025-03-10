package graphInterface;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import dataModel.Employee;

public class View {
    private JFrame frame;
    private JTextField employeeNameInput;
    private JTextField taskTypeInput;
    private JTextField taskIdInput;
    private JTextField taskStatusInput;
    private JTextField employeeIdInput;
    private JButton addEmployeeButton;
    private JButton addTaskButton;
    private JButton assignTaskButton;
    private JButton viewEmployeesButton;
    private JButton modifyTaskStatusButton;
    private JButton viewStatisticsButton;
    private JTextArea displayArea;

    public View() {
        frame = new JFrame("Project Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new GridLayout(0, 2));

        employeeNameInput = new JTextField();
        taskTypeInput = new JTextField();
        taskIdInput = new JTextField();
        taskStatusInput = new JTextField();
        employeeIdInput = new JTextField();
        addEmployeeButton = new JButton("Add Employee");
        addTaskButton = new JButton("Add Task");
        assignTaskButton = new JButton("Assign Task");
        viewEmployeesButton = new JButton("View Employees");
        modifyTaskStatusButton = new JButton("Modify Task Status");
        viewStatisticsButton = new JButton("View Statistics");
        displayArea = new JTextArea();

        frame.add(new JLabel("Employee Name:"));
        frame.add(employeeNameInput);
        frame.add(new JLabel("Task Type:"));
        frame.add(taskTypeInput);
        frame.add(new JLabel("Task ID:"));
        frame.add(taskIdInput);
        frame.add(new JLabel("Task Status:"));
        frame.add(taskStatusInput);
        frame.add(new JLabel("Employee ID:"));
        frame.add(employeeIdInput);
        frame.add(addEmployeeButton);
        frame.add(addTaskButton);
        frame.add(assignTaskButton);
        frame.add(viewEmployeesButton);
        frame.add(modifyTaskStatusButton);
        frame.add(viewStatisticsButton);
        frame.add(new JScrollPane(displayArea));

        frame.setVisible(true);
    }

    public String getEmployeeNameInput() {
        return employeeNameInput.getText();
    }

    public String getTaskTypeInput() {
        return taskTypeInput.getText();
    }

    public int getTaskIdInput() {
        return Integer.parseInt(taskIdInput.getText());
    }

    public String getTaskStatusInput() {
        return taskStatusInput.getText();
    }

    public int getEmployeeIdInput() {
        return Integer.parseInt(employeeIdInput.getText());
    }

    public JButton getAddEmployeeButton() {
        return addEmployeeButton;
    }

    public JButton getAddTaskButton() {
        return addTaskButton;
    }

    public JButton getAssignTaskButton() {
        return assignTaskButton;
    }

    public JButton getViewEmployeesButton() {
        return viewEmployeesButton;
    }

    public JButton getModifyTaskStatusButton() {
        return modifyTaskStatusButton;
    }

    public JButton getViewStatisticsButton() {
        return viewStatisticsButton;
    }

    public void displayEmployees(List<Employee> employees) {
        displayArea.setText("");
        for (Employee employee : employees) {
            displayArea.append(employee.toString() + "\n");
        }
    }

    public void displayStatistics(String statistics) {
        displayArea.setText(statistics);
    }
    public JFrame getFrame() {
        return frame;
    }
}