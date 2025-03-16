package business;

import java.io.Serializable;
public sealed abstract class Task implements Serializable permits SimpleTask, ComplexTask{
    private static final long serialVersionUID = 1L;

    private String description;
    private String status;//uncompleted or completed

    public Task(String description) {
        this.description = description;
        this.status = "uncompleted";
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }


    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract int estimateDuraion();
}
