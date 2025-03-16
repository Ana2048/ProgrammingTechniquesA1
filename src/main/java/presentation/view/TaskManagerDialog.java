package presentation.view;

import business.Employee;
import business.Task;
import business.logic.TasksManagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class TaskManagerDialog extends JDialog {

    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JButton toggleTaskButton;
    private JButton closeButton;

    private Employee employee;
    private TasksManagement tasksManagement;;

    public TaskManagerDialog(JFrame parent, Employee employee) {
        super(parent, "Task Manager", true);
        this.employee = employee;
        this.tasksManagement = new TasksManagement();

        setLayout(new BorderLayout());
        setSize(500, 500);
        setLocationRelativeTo(parent);

        tableModel = new DefaultTableModel(new Object[]{"Task Name", "Status", "Duration"}, 0);
        taskTable = new JTable(tableModel);
        loadTask();

        JScrollPane scrollPane = new JScrollPane(taskTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        toggleTaskButton = new JButton("Toggle Task");
        closeButton = new JButton("Close");

        buttonPanel.add(toggleTaskButton);
        buttonPanel.add(closeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        toggleTaskButton.addActionListener(e->toggleTaskStatus());
        closeButton.addActionListener(e->dispose());
    }

    private void loadTask(){
        tableModel.setRowCount(0);
        List<Task> tasks = employee.getTasks();

        for (Task task : tasks) {
            tableModel.addRow(new Object[]{task.getDescription(), task.getStatus(), task.estimateDuraion()});
        }
    }

    private void toggleTaskStatus(){
        int selectedRow = taskTable.getSelectedRow();
        if(selectedRow == -1){
            JOptionPane.showMessageDialog(this, "Please select a task to toggle status");
            return;
        }
        Task task = employee.getTasks().get(selectedRow);
        tasksManagement.modifyTaskStatus(task, task.getStatus().equals("Completed") ? "Pending" : "Completed");

        tableModel.setValueAt(task.getStatus(), selectedRow, 1);

        JOptionPane.showMessageDialog(this, "Task status toggled successfully");
        loadTask();
    }

}
