package presentation.controller;

import business.ComplexTask;
import business.Employee;
import business.SimpleTask;
import business.Task;
import business.logic.TasksManagement;
import business.logic.Utility;
import presentation.model.EmployeeTableModel;
import presentation.view.MainFrame;
import presentation.view.EmployeeListFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.xml.crypto.Data;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import data.DataManager;
import presentation.view.SubTaskManagerDialog;
import presentation.view.TaskManagerDialog;

public class MainController {

    private MainFrame mainFrame;
    private List<Employee> employees;
    private List<Task> tasks;
    private TasksManagement tasksManagement;
    private List<Task> displayedTasks=new ArrayList<>();

    public MainController(MainFrame mainFrame, List<Employee> employees) {
        this.mainFrame = mainFrame;
        this.employees = employees;
        this.tasks = DataManager.loadTasks();
        this.tasksManagement = new TasksManagement();

        populateEmployeeTable();
        populateTaskTable();
        initEmployeeListeners();
        initTaskListeners();
        initStatisticsListeners();
        initShowEmployeeListListener();
    }

    private void populateEmployeeTable() {
        var panel = mainFrame.getEmployeePanel();
        EmployeeTableModel model = panel.getTableModel();
        for (Employee employee : employees) {
            model.addRow(new Object[]{employee.getId(), employee.getName()});
        }
    }
    private void populateTaskTable() {
        var panel = mainFrame.getTaskPanel();
        DefaultTableModel model = panel.getTableModel();
        displayedTasks.clear();

        for (Task task : tasks) {
            displayedTasks.add(task);
            String type = task instanceof SimpleTask ? "SimpleTask" : "ComplexTask"; // sau cum ai tu
            model.addRow(new Object[]{
                    task.getDescription(),
                    type,
                    task.getStatus(),
                    task.estimateDuraion()
            });
        }
    }


    private void initShowEmployeeListListener() {
        mainFrame.getShowEmployeeListButton().addActionListener(e -> {
            new EmployeeListFrame(employees).setVisible(true);
        });
    }

    private void initEmployeeListeners() {
        var panel = mainFrame.getEmployeePanel();

        panel.getAddButton().addActionListener(e -> {
            try {
                int id = Integer.parseInt(panel.getIdField().getText());
                String name = panel.getNameField().getText();
                for(Employee emp: employees){
                    if(emp.getId() == id){
                        showError("Employee with this id already exists.");
                        return;
                    }
                }
                Employee employee = new Employee(name, id);
                employees.add(employee);

                panel.getTableModel().addRow(new Object[]{id, name});
                panel.getIdField().setText("");
                panel.getNameField().setText("");

                DataManager.saveEmployees(employees);
            } catch (Exception ex) {
                showError("Invalid input for Employee.");
            }
        });

        panel.getDeleteButton().addActionListener(e -> {
            int row = panel.getEmployeeTable().getSelectedRow();
            if (row != -1) {
                employees.remove(row);
                panel.getTableModel().removeRow(row);
                DataManager.saveEmployees(employees);
            }
        });

        panel.getViewTaskButton().addActionListener(e -> {
            int row = panel.getEmployeeTable().getSelectedRow();
            if (row != -1) {
                Employee employee = employees.get(row);
                new TaskManagerDialog(mainFrame, employee).setVisible(true);
            }

            DataManager.saveEmployees(employees);
        });
    }

    private void initTaskListeners() {
        var panel = mainFrame.getTaskPanel();

        panel.getAddSimpleTaskButton().addActionListener(e -> {
            try {
                String name = panel.getNameField().getText();
                int start = Integer.parseInt(panel.getStartHourField().getText());
                int end = Integer.parseInt(panel.getEndHourField().getText());

                SimpleTask task = new SimpleTask(name, start, end);
                tasks.add(task);

                panel.getTableModel().addRow(new Object[]{name, "SimpleTask", task.getStatus(), task.estimateDuraion()});
                clearTaskFields(panel);

                DataManager.saveTasks(tasks);
            } catch (Exception ex) {
                showError("Invalid input for Simple Task.");
            }


        });

        panel.getAddComplexTaskButton().addActionListener(e -> {
            try {
                String name = panel.getNameField().getText();
                int start = Integer.parseInt(panel.getStartHourField().getText());
                int end = Integer.parseInt(panel.getEndHourField().getText());

                ComplexTask complexTask = new ComplexTask(name); // Sau cum îl ai tu

                // ➡️ Deschide dialogul pentru adăugat Subtask-uri
                SubTaskManagerDialog dialog = new SubTaskManagerDialog(mainFrame); // Sau orice JFrame ai
                dialog.setVisible(true); // Blochează până închizi dialogul

                List<SimpleTask> subtasks = dialog.getSubtasks();
                for (SimpleTask st : subtasks) {
                    complexTask.addSubTask(st); // Metoda ta din ComplexTask
                }

                tasks.add(complexTask);

                panel.getTableModel().addRow(new Object[]{
                        name,
                        "ComplexTask",
                        complexTask.getStatus(),
                        complexTask.estimateDuraion()
                });

                clearTaskFields(panel);
                DataManager.saveTasks(tasks);

            } catch (Exception ex) {
                showError("Invalid input for Complex Task.");
            }
        });


        panel.getAssignTaskButton().addActionListener(e -> {
            int taskIndex = panel.getTaskTable().getSelectedRow();

            if (taskIndex == -1) {
                showError("Select a task first!");
                return;
            }

            if (employees.isEmpty()) {
                showError("No employees available to assign the task.");
                return;
            }

            // Creăm un ComboBox cu numele angajaților
            String[] employeeNames = employees.stream()
                    .map(Employee::getName)
                    .toArray(String[]::new);

            JComboBox<String> employeeComboBox = new JComboBox<>(employeeNames);

            int option = JOptionPane.showConfirmDialog(
                    null,
                    employeeComboBox,
                    "Select Employee to Assign Task",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION) {
                String selectedName = (String) employeeComboBox.getSelectedItem();

                // Căutăm employee-ul după nume
                Employee selectedEmployee = employees.stream()
                        .filter(emp -> emp.getName().equals(selectedName))
                        .findFirst()
                        .orElse(null);

                if (selectedEmployee != null) {
                    Task task = tasks.get(taskIndex);

                    tasksManagement.assignTask(selectedEmployee, task);
                    DataManager.saveTasks(tasks);
                    showMessage("Task assigned to employee: " + selectedEmployee.getName());

                    DataManager.saveEmployees(employees);
                } else {
                    showError("Selected employee not found.");
                }
            } else {
                showMessage("Assignment cancelled.");
            }
        });

        panel.getModifyTaskButton().addActionListener(e -> {
            int selectedRow=panel.getTaskTable().getSelectedRow();
            DefaultTableModel model = panel.getTableModel();

            if(selectedRow>=0){
                Task selectedTask=displayedTasks.get(selectedRow);
                String status=selectedTask.getStatus();
                if(status.equals("completed")){
                    selectedTask.setStatus("uncompleted");
                }else{
                    selectedTask.setStatus("completed");
                }

                model.setValueAt(selectedTask.getStatus(),selectedRow,2);
            }

        });

        panel.getDeleteTaskButton().addActionListener(e -> {
            int taskIndex = panel.getTaskTable().getSelectedRow();
            if (taskIndex == -1) {
                showError("Select a task to delete.");
                return;
            }

            tasks.remove(taskIndex);
            DefaultTableModel model = panel.getTableModel();
            model.removeRow(taskIndex);
            DataManager.saveTasks(tasks);
        });
    }

    private void initStatisticsListeners() {
        var panel = mainFrame.getStatisticsPanel();

        panel.getShowStatisticsButton().addActionListener(e -> {
            StringBuilder sb = new StringBuilder();

            sb.append("Employees with > 40 hours:\n");
            var overworked = Utility.filterEmployeesByWorkDuration(DataManager.loadEmployees(),40);
            for (Employee v : overworked) {
                sb.append("- ").append(v.getName()).append(" (")
                        .append(tasksManagement.calculateEmployeeWork(v)).append(" hours)\n");
            }

            sb.append("\nTasks completed/uncompleted:\n");
            var stats = Utility.countCompletedAndUncompletedTasks(DataManager.loadEmployees());
            for (var entry : stats.entrySet()) {
                sb.append("- ").append(entry.getKey()).append(": ")
                        .append(entry.getValue().get("completed")).append(" completed, ")
                        .append(entry.getValue().get("uncompleted")).append(" uncompleted\n");
            }

            panel.getStatisticsArea().setText(sb.toString());
        });
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(mainFrame, message, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearTaskFields(presentation.view.TaskPanel panel) {
        panel.getNameField().setText("");
        panel.getStartHourField().setText("");
        panel.getEndHourField().setText("");
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}
