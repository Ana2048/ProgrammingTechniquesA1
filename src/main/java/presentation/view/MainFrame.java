package presentation.view;
import business.Employee;

import javax.swing.*;
import java.util.List;

public class MainFrame extends JFrame {

    private EmployeePanel employeePanel;
    private TaskPanel taskPanel;
    private StatisticsPanel statisticsPanel;
    private JButton showEmployeeListButton;

    public MainFrame(List<Employee> employees){

        setTitle("Task Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showEmployeeListButton = new JButton("Show Employee List");
        employeePanel = new EmployeePanel(employees);
        taskPanel = new TaskPanel();
        statisticsPanel = new StatisticsPanel();

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Employee", employeePanel);
        tabbedPane.addTab("Task", taskPanel);
        tabbedPane.addTab("Statistics", statisticsPanel);

        add(tabbedPane);
    }

    public EmployeePanel getEmployeePanel() {
        return employeePanel;
    }

    public TaskPanel getTaskPanel() {
        return taskPanel;
    }

    public StatisticsPanel getStatisticsPanel() {
        return statisticsPanel;
    }

    public JButton getShowEmployeeListButton() {
        return showEmployeeListButton;
    }

}
