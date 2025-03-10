package dataModel;

public non-sealed class SimpleTask extends Task {
    private int startHour;
    private int endHour;
    public SimpleTask(int id, String status) {
        super(id, status);
    }
    public int estimateDuration(){
        return endHour - startHour;
    }
}
