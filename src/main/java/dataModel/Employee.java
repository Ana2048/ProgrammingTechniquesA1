package dataModel;

import java.util.ArrayList;
import java.util.List;

public class Employee {
    private int idEmployee;
    private String name;

    public Employee(int idEmployee, String name) {
        this.idEmployee = idEmployee;
        this.name = name;
    }



    public int getIdEmployee() {
        return idEmployee;
    }
    public void setIdEmployee(int idEmployee) {
        this.idEmployee = idEmployee;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getId() {

        return idEmployee;
    }

    public void addTask(Task task) {
        // Assuming you have a list to store tasks
        List<Task> tasks = new ArrayList<>();
        tasks.add(task);
    }

    public String toString() {
        return "Employee{" +
                "idEmployee=" + idEmployee +
                ", name='" + name + '\'' +
                '}';
    }
}
