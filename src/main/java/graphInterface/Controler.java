package graphInterface;

import dataModel.ComplexTask;
import dataModel.SimpleTask;
import dataModel.Task;
import dataModel.Employee;
import businessLogic.Utility;

import java.util.List;

public class Controler {
    private Model model;
    private View view;

    public Controler(Model model, View view) {
        this.model = model;
        this.view = view;
        initView();
    }

    public void initView() {
        view.getAddEmployeeButton().addActionListener(e -> addEmployee());
        view.getAddTaskButton().addActionListener(e -> addTask());
        view.getAssignTaskButton().addActionListener(e -> openAssignTaskDialog());
        view.getViewEmployeesButton().addActionListener(e -> viewEmployees());
        view.getModifyTaskStatusButton().addActionListener(e -> openModifyTaskStatusDialog());
    }

    private void addEmployee() {
        String name = view.getEmployeeNameInput();
        int id = view.getEmployeeIdInput();
        model.addEmployee(new Employee(id, name));
    }

    private void addTask() {
        String taskType = view.getTaskTypeInput();
        int id = view.getTaskIdInput();
        String status = view.getTaskStatusInput();
        Task task;
        if ("simple".equalsIgnoreCase(taskType)) {
            task = new SimpleTask(id, status);
        } else {
            task = new ComplexTask(id, status);
        }
        model.addTask(task);
    }

    private void openAssignTaskDialog() {
        AssignTaskDialog dialog = new AssignTaskDialog(view.getFrame());
        dialog.getAssignButton().addActionListener(e -> {
            int employeeId = dialog.getEmployeeIdInput();
            int taskId = dialog.getTaskIdInput();
            model.assignTaskToEmployee(employeeId, taskId);
            dialog.dispose();
        });
        dialog.setVisible(true);
    }

    private void openModifyTaskStatusDialog() {
        ModifyTaskStatusDialog dialog = new ModifyTaskStatusDialog(view.getFrame());
        dialog.getModifyButton().addActionListener(e -> {
            int taskId = dialog.getTaskIdInput();
            String newStatus = dialog.getTaskStatusInput();
            model.modifyTaskStatus(taskId, newStatus);
            dialog.dispose();
        });
        dialog.setVisible(true);
    }

    private void viewEmployees() {
        List<Employee> employees = model.getEmployees();
        view.displayEmployees(employees);
    }
}