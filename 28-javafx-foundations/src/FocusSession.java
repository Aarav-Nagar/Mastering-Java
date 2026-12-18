/** Holds the presentation-independent state used by the Focus Planner UI. */
public final class FocusSession {
    private String task = "No task selected";
    private String energy = "Steady";
    private int minutes = 30;

    public void configure(String task, String energy, int minutes) {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("Task cannot be blank.");
        }
        if (energy == null || energy.trim().isEmpty()) {
            throw new IllegalArgumentException("Energy cannot be blank.");
        }
        if (minutes < 15 || minutes > 90) {
            throw new IllegalArgumentException("Minutes must be from 15 to 90.");
        }
        this.task = task.trim();
        this.energy = energy;
        this.minutes = minutes;
    }

    public String getTask() {
        return task;
    }

    public String getEnergy() {
        return energy;
    }

    public int getMinutes() {
        return minutes;
    }

    public double readiness() {
        return "No task selected".equals(task) ? 0.0 : Math.min(1.0, minutes / 60.0);
    }
}
