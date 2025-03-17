package business;

import java.util.ArrayList;
import java.util.List;

public final class ComplexTask extends Task {
    private static final long serialVersionUID = 1L;

    private List<SimpleTask> subTasks;

    public ComplexTask(String description) {
        super(description);
        this.subTasks = new ArrayList<>();
    }

    public void addSubTask(SimpleTask task){
        subTasks.add(task);
    }

    public void removeSubTask(Task task){
        subTasks.remove(task);
    }

    public List<SimpleTask> getSubTasks() {
        return subTasks;
    }

    @Override
    public int estimateDuraion() {
        int sum = 0;
        for (Task task : subTasks) {
            sum += task.estimateDuraion();
        }
        return sum;
    }

    @Override
    public String toString() {
        return "ComplexTask{" + "subTasks=" + subTasks + '}';
    }
}
