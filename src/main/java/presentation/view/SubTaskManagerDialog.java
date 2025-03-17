package presentation.view;

import business.SimpleTask;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SubTaskManagerDialog extends JDialog {

    private List<SimpleTask> subtasks = new ArrayList<>();

    private JTextField nameField;
    private JTextField startField;
    private JTextField endField;
    private DefaultListModel<String> listModel;

    public SubTaskManagerDialog(JFrame parent) {
        super(parent, "Add Subtasks", true);

        initComponents();

        pack();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        nameField = new JTextField(10);
        startField = new JTextField(5);
        endField = new JTextField(5);
        listModel = new DefaultListModel<>();

        JButton addButton = new JButton("Add Subtask");
        JButton doneButton = new JButton("Done");

        JList<String> subtaskList = new JList<>(listModel);

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int start = Integer.parseInt(startField.getText());
                int end = Integer.parseInt(endField.getText());

                SimpleTask subtask = new SimpleTask(name, start, end);
                subtasks.add(subtask);

                listModel.addElement(name + " (" + start + "-" + end + ")");
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid subtask input!");
            }
        });

        doneButton.addActionListener(e -> dispose());

        setLayout(new BorderLayout());


        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;


        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Name:"), gbc);

        gbc.gridx = 1;
        inputPanel.add(nameField, gbc);


        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Start:"), gbc);

        gbc.gridx = 1;
        inputPanel.add(startField, gbc);


        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("End:"), gbc);

        gbc.gridx = 1;
        inputPanel.add(endField, gbc);


        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        inputPanel.add(addButton, gbc);


        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(subtaskList), BorderLayout.CENTER);
        add(doneButton, BorderLayout.SOUTH);
    }

    private void clearFields() {
        nameField.setText("");
        startField.setText("");
        endField.setText("");
    }

    public List<SimpleTask> getSubtasks() {
        return subtasks;
    }
}
