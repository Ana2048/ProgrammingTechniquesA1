package dataModel;

public sealed abstract class Task permits SimpleTask, ComplexTask{
    private int id;
    private String status;
    public Task(int id, String status) {
        this.id = id;
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public int estimateDuration(){
        return 0;
    }
}