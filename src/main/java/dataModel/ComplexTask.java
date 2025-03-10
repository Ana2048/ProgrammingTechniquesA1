package dataModel;

import java.util.List;

public non-sealed class ComplexTask extends Task {
    private List<Task> tasks;
    public ComplexTask(int id, String status) {
        super(id, status);
    }
    public List<Task> getTasks() {
        return tasks;
    }
    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
    public int estimateDuration(){
        int duration = 0;
        for (Task task : tasks) {
            duration += task.estimateDuration();
        }
        return duration;
    }
}
