/**
 * Mutable model for one short, intentional study session.
 */
public final class StudySprint {
    private final String topic;
    private final int plannedMinutes;
    private int completedMinutes;

    public StudySprint(String topic, int plannedMinutes) {
        if (topic == null || topic.trim().isEmpty()) {
            throw new IllegalArgumentException("A topic is required.");
        }
        if (plannedMinutes < 5) {
            throw new IllegalArgumentException("Plan at least five minutes.");
        }
        this.topic = topic.trim();
        this.plannedMinutes = plannedMinutes;
    }

    public void recordFiveMinutes() {
        completedMinutes = Math.min(plannedMinutes, completedMinutes + 5);
    }

    public void resetProgress() {
        completedMinutes = 0;
    }

    public String getTopic() {
        return topic;
    }

    public int getPlannedMinutes() {
        return plannedMinutes;
    }

    public int getCompletedMinutes() {
        return completedMinutes;
    }

    public double progress() {
        return (double) completedMinutes / plannedMinutes;
    }

    public boolean isComplete() {
        return completedMinutes >= plannedMinutes;
    }
}
