package businessLogic;

import dataModel.Employee;
import dataModel.Task;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Utility {



    public void displayEmployeesWithWorkDurationGreaterThan40Hours(TaskManagement taskManagement) {
        taskManagement.getMap().entrySet().stream()
                .filter(entry -> taskManagement.calculateEmployeeWorkDuration(entry.getKey().getIdEmployee()) > 40)
                .sorted((entry1, entry2) -> Integer.compare(
                        taskManagement.calculateEmployeeWorkDuration(entry1.getKey().getIdEmployee()),
                        taskManagement.calculateEmployeeWorkDuration(entry2.getKey().getIdEmployee())))
                .forEach(entry -> System.out.println(entry.getKey().getName()));
    }

    public Map<String, Map<String, Integer>> calculateTaskStatusCounts(TaskManagement taskManagement) {
        Map<String, Map<String, Integer>> result = new HashMap<>();
        for (Map.Entry<Employee, List<Task>> entry : taskManagement.getMap().entrySet()) {
            String employeeName = entry.getKey().getName();
            Map<String, Integer> statusCounts = new HashMap<>();
            statusCounts.put("Completed", 0);
            statusCounts.put("Uncompleted", 0);
            for (Task task : entry.getValue()) {
                if ("completed".equals(task.getStatus())) {
                    statusCounts.put("Completed", statusCounts.get("Completed") + 1);
                } else {
                    statusCounts.put("Uncompleted", statusCounts.get("Uncompleted") + 1);
                }
            }
            result.put(employeeName, statusCounts);
        }
        return result;
    }
}
