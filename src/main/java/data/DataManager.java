package data;
import business.Employee;
import business.Task;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    public static final String EMPLOYEE_FILE="employees.ser";
    public static final String TASK_FILE="tasks.ser";

    public static void saveEmployees(List<Employee> employees){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(EMPLOYEE_FILE))){
            out.writeObject(employees);
            System.out.println("Employees saved successfully");
        }catch (IOException e){
            System.err.println("Error saving employees"+ e.getMessage());
        }
    }

    public static void saveTasks(List<Task> tasks) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(TASK_FILE))) {
            out.writeObject(tasks);
            System.out.println("Tasks saved successfully");
        } catch (IOException e) {
            System.err.println("Error saving tasks" + e.getMessage());
        }
    }

    public static List<Employee> loadEmployees(){
        File file= new File(EMPLOYEE_FILE);
        if(!file.exists()){
            System.out.println("No saved employees found");
            return new ArrayList<>();
        }

        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(EMPLOYEE_FILE))){
            List<Employee> employees = (List<Employee>) in.readObject();
            System.out.println("Employees loaded successfully");
            return employees;
        }catch (IOException | ClassNotFoundException e){
            System.err.println("Error loading employees"+ e.getMessage());
            return new ArrayList<>();
        }

    }

    public static List<Task> loadTasks() {
        File file = new File(TASK_FILE);
        if (!file.exists()) {
            System.out.println("No saved tasks found");
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(TASK_FILE))) {
            List<Task> tasks = (List<Task>) in.readObject();
            System.out.println("Tasks loaded successfully");
            return tasks;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading tasks" + e.getMessage());
            return new ArrayList<>();
        }
    }
}
