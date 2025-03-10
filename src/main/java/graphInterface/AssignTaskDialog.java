package graphInterface;

import javax.swing.*;
import java.awt.*;

public class AssignTaskDialog extends JDialog {
    private JTextField employeeIdInput;
    private JTextField taskIdInput;
    private JButton assignButton;

    public AssignTaskDialog(JFrame parent) {
        super(parent, "Assign Task", true);
        setLayout(new GridLayout(3, 2));

        employeeIdInput = new JTextField();
        taskIdInput = new JTextField();
        assignButton = new JButton("Assign");

        add(new JLabel("Employee ID:"));
        add(employeeIdInput);
        add(new JLabel("Task ID:"));
        add(taskIdInput);
        add(assignButton);

        setSize(300, 150);
        setLocationRelativeTo(parent);
    }

    public int getEmployeeIdInput() {
        return Integer.parseInt(employeeIdInput.getText());
    }

    public int getTaskIdInput() {
        return Integer.parseInt(taskIdInput.getText());
    }

    public JButton getAssignButton() {
        return assignButton;
    }
}