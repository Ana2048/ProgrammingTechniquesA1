package business;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private int id;
    private List<Task> tasks;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id){
        this.id=id;
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    public void removeTask(Task task){
        tasks.remove(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }
}
