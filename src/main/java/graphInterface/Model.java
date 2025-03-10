package graphInterface;

import dataModel.ComplexTask;
import dataModel.Task;
import dataModel.Employee;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private List<Employee> employees;
    private List<Task> tasks;

    public Model() {
        employees = new ArrayList<>();
        tasks = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void assignTaskToEmployee(int employeeId, int taskId) {
        Employee employee = findEmployeeById(employeeId);
        Task task = findTaskById(taskId);
        if (employee != null && task != null) {
            employee.addTask(task);
        }
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void modifyTaskStatus(int taskId, String newStatus) {
        Task task = findTaskById(taskId);
        if (task != null) {
            task.setStatus(newStatus);
        }
    }

    private Employee findEmployeeById(int id) {
        return employees.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }

    private Task findTaskById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }
}