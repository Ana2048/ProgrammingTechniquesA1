package presentation.view;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
public class TaskPanel extends JPanel{

    private JTable taskTable;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField startHourField;
    private JTextField endHourField;

    private JButton addSimpleTaskButton;
    private JButton addComplexTaskButton;
    private JButton assignTaskButton;
    private JButton deleteTaskButton;
    private JButton modifyTaskButton;

    public TaskPanel(){

        setLayout(new BorderLayout());

        tableModel= new DefaultTableModel(new Object[]{"Task Name", "Type", "Status", "Duration" },0);
        taskTable = new JTable(tableModel);

        taskTable.setFillsViewportHeight(true);
        taskTable.setRowHeight(25);
        taskTable.getTableHeader().setFont(new Font("Calibri", Font.BOLD, 14));
        taskTable.setFont(new Font("Calibri", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(taskTable);

        JPanel formPanel=createFormPanel();

        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.EAST);

        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    }

    private JPanel createFormPanel(){

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.white);
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont=new Font("Calibri", Font.BOLD, 14);
        Font fieldFont=new Font("Calibri", Font.PLAIN, 14);

        c.gridx=0;
        c.gridy=0;
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        formPanel.add(nameLabel, c);

        c.gridx=1;
        nameField = new JTextField();
        nameField.setFont(fieldFont);
        formPanel.add(nameField, c);

        c.gridx=0;
        c.gridy=1;
        JLabel startHourLabel = new JLabel("Start Hour:");
        startHourLabel.setFont(labelFont);
        formPanel.add(startHourLabel, c);

        c.gridx=1;
        startHourField = new JTextField();
        startHourField.setFont(fieldFont);
        formPanel.add(startHourField, c);

        c.gridx=0;
        c.gridy=2;
        JLabel endHourLabel = new JLabel("End Hour:");
        endHourLabel.setFont(labelFont);
        formPanel.add(endHourLabel, c);

        c.gridx=1;
        endHourField = new JTextField();
        endHourField.setFont(fieldFont);
        formPanel.add(endHourField, c);

        c.gridx=0;
        c.gridy=3;
        addSimpleTaskButton = new JButton("Add Simple Task");
        formPanel.add(addSimpleTaskButton, c);

        c.gridx=1;
        addComplexTaskButton = new JButton("Add Complex Task");
        formPanel.add(addComplexTaskButton, c);

        c.gridx=0;
        c.gridy=4;
        assignTaskButton = new JButton("Assign Task");
        formPanel.add(assignTaskButton, c);

        c.gridx=1;
        deleteTaskButton = new JButton("Delete Task");
        formPanel.add(deleteTaskButton, c);

        c.gridx=0;
        c.gridy=5;
        modifyTaskButton = new JButton("Modify Task");
        formPanel.add(modifyTaskButton, c);

        return formPanel;
    }

    public JTable getTaskTable() {
        return taskTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getStartHourField() {
        return startHourField;
    }

    public JTextField getEndHourField() {
        return endHourField;
    }

    public JButton getAddSimpleTaskButton() {
        return addSimpleTaskButton;
    }

    public JButton getAddComplexTaskButton() {
        return addComplexTaskButton;
    }

    public JButton getAssignTaskButton() {
        return assignTaskButton;
    }

    public JButton getDeleteTaskButton() {
        return deleteTaskButton;
    }

    public JButton getModifyTaskButton() {
        return modifyTaskButton;
    }

    public AbstractButton getAddButton() {
        return null;
    }

    public AbstractButton getStartField() {
        return null;
    }

    public AbstractButton getEndField() {
        return null;
    }
}