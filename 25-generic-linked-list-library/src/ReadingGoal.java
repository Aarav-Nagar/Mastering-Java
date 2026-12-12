import java.util.Objects;

/** A value object used to show that the list works beyond String values. */
public final class ReadingGoal {
    private final String title;
    private final int minutes;

    public ReadingGoal(String title, int minutes) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("A reading goal needs a title.");
        }
        if (minutes <= 0) {
            throw new IllegalArgumentException("Minutes must be positive.");
        }
        this.title = title;
        this.minutes = minutes;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ReadingGoal)) {
            return false;
        }
        ReadingGoal goal = (ReadingGoal) other;
        return minutes == goal.minutes && title.equals(goal.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, minutes);
    }

    @Override
    public String toString() {
        return title + " (" + minutes + " min)";
    }
}
