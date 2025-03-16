package business.logic;

import business.Employee;
import business.Task;

public class TasksManagement {

    public void assignTask(Employee employee, Task task){
        employee.addTask(task);
    }

    public int calculateEmployeeWork(Employee employee){
        int sum = 0;
        for (Task task : employee.getTasks()) {
            sum += task.estimateDuraion();
        }
        return sum;
    }

    public void modifyTaskStatus(Task task, String status){
        task.setStatus(status);
    }
}
