package org.example;

import dataModel.SimpleTask;
import graphInterface.Controler;
import graphInterface.Model;
import graphInterface.View;
import dataModel.Employee;
import dataModel.Task;
import dataModel.ComplexTask;

public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        // Initialize the model, view, and controller
        Model model = new Model();
        View view = new View();
        Controler controler = new Controler(model, view);

        // Add some employees
        model.addEmployee(new Employee(1,"John Doe"));
        model.addEmployee(new Employee(2,"Jane Smith"));

        // Add some tasks
        Task task1 = new SimpleTask(1, "uncompleted");
        Task task2 = new ComplexTask(2, "uncompleted");
        model.addTask(task1);
        model.addTask(task2);

        // Assign tasks to employees
        model.assignTaskToEmployee(1, 1); // Assign task1 to employee with ID 1
        model.assignTaskToEmployee(2, 2); // Assign task2 to employee with ID 2

        // Modify task status
        model.modifyTaskStatus(1, "completed");

        // View employees and their tasks
        view.displayEmployees(model.getEmployees());

        // View statistics
        view.displayStatistics("Sample statistics");
    }
}