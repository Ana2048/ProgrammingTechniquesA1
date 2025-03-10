package businessLogic;

import dataModel.Employee;
import dataModel.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement {
    private Map<Employee, List<Task>> map;

    public TaskManagement() {
        map = new HashMap<>();
    }
    public void assignTaskToEmployee(int idEmployee, Task task) {

        //assign a task to an employee
        Employee employee = null;
    for (Employee emp : map.keySet()) {
        if (emp.getIdEmployee() == idEmployee) {
            employee = emp;
            break;
        }
    }
    if (employee == null) {
        throw new IllegalArgumentException("Employee not found");
    }
    map.computeIfAbsent(employee, k -> new ArrayList<>()).add(task);

    }
    public int calculateEmployeeWorkDuration(int employeeId) {
        //calculate the total duration of the tasks assigned to an employee
        Employee employee = null;
        for (Employee emp : map.keySet()) {
            if (emp.getIdEmployee() == employeeId) {
                employee = emp;
                break;
            }
        }
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }
        int duration = 0;
        for (Task task : map.get(employee)) {
            duration += task.estimateDuration();
        }
        return duration;

    }
    public int modifyTaskStatus(int employeeId, int taskId) {
        //modify the status of a task assigned to an employee in completed or uncompleted
        Employee employee = null;
        for (Employee emp : map.keySet()) {
            if (emp.getIdEmployee() == employeeId) {
                employee = emp;
                break;
            }
        }
        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }
        for (Task task : map.get(employee)) {
            if (task.getId() == taskId) {
                if (task.getStatus().equals("completed")) {
                    task.setStatus("uncompleted");
                } else {
                    task.setStatus("completed");
                }
                return 1;
            }
        }
        return 0;


    }

    public Map<Employee, List<Task>> getMap() {
        return map;
    }
}
