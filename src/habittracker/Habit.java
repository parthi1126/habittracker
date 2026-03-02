package habittracker;

import java.time.LocalDate;

public class Habit {
    private String name;
    private String description;
    private boolean doneToday;
    private int timesCompleted;
    private LocalDate lastCompleted;

    public Habit(String name, String description) {
        this.name = name;
        this.description = description;
        this.doneToday = false;
        this.timesCompleted = 0;
        this.lastCompleted = null;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String newDesc) {
        this.description = newDesc;
    }

    public boolean isDoneToday() {
        // Reset if new day
        if (lastCompleted != null && !lastCompleted.equals(LocalDate.now())) {
            doneToday = false;
        }
        return doneToday;
    }

    public void markDone() {
        doneToday = true;
        timesCompleted++;
        lastCompleted = LocalDate.now();
    }

    public int getTimesCompleted() {
        return timesCompleted;
    }

    @Override
    public String toString() {
        String status = isDoneToday() ? "✓ DONE TODAY" : "NOT YET";
        return name + " (" + description + ")  →  " + status + "  (done " + timesCompleted + " times)";
    }
}