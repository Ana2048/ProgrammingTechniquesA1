package graphInterface;

import javax.swing.*;
import java.awt.*;

public class ModifyTaskStatusDialog extends JDialog {
    private JTextField taskIdInput;
    private JTextField taskStatusInput;
    private JButton modifyButton;

    public ModifyTaskStatusDialog(JFrame parent) {
        super(parent, "Modify Task Status", true);
        setLayout(new GridLayout(3, 2));

        taskIdInput = new JTextField();
        taskStatusInput = new JTextField();
        modifyButton = new JButton("Modify");

        add(new JLabel("Task ID:"));
        add(taskIdInput);
        add(new JLabel("New Status:"));
        add(taskStatusInput);
        add(modifyButton);

        setSize(300, 150);
        setLocationRelativeTo(parent);
    }

    public int getTaskIdInput() {
        return Integer.parseInt(taskIdInput.getText());
    }

    public String getTaskStatusInput() {
        return taskStatusInput.getText();
    }

    public JButton getModifyButton() {
        return modifyButton;
    }
}