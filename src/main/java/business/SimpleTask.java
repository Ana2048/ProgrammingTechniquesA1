package business;

public final class SimpleTask extends Task {

    private static final long serialVersionUID = 1L;

    private int startHour;
    private int endHour;

    public SimpleTask(String description, int startHour, int endHour) {
        super(description);
        this.startHour = startHour;
        this.endHour = endHour;
    }

    @Override
    public int estimateDuraion() {
        return endHour - startHour;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }

    @Override
    public String toString() {
        return "SimpleTask{ " + getDescription()+  " startHour=" + startHour + ", endHour=" + endHour + '}';
    }
}
