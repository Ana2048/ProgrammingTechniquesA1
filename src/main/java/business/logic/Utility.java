package business.logic;

import business.Employee;
import business.Task;

import java.util.*;

public class Utility {

    public static List<Employee> filterEmployeesByWorkDuration(List<Employee> employees, int duration){
        List<Employee> filteredEmployees = new ArrayList<>();
        for (Employee employee : employees) {
            int sum = 0;
            for (Task task : employee.getTasks()) {
                sum += task.estimateDuraion();
            }
            if(sum >= duration){
                filteredEmployees.add(employee);
            }
        }
        return filteredEmployees;
    }

    public static Map<String, Map<String,Integer>> countCompletedAndUncompletedTasks(List<Employee> employees){
        Map<String, Map<String,Integer>> result = new HashMap<>();
        for (Employee employee : employees) {
            Map<String,Integer> statusCount = new HashMap<>();
            int completed = 0;
            int uncompleted = 0;
            for (Task task : employee.getTasks()) {
                if(task.getStatus().equals("completed")){
                    completed++;
                }else{
                    uncompleted++;
                }
            }
            statusCount.put("completed",completed);
            statusCount.put("uncompleted",uncompleted);
            result.put(employee.getName(),statusCount);
        }
        return result;
    }
}
