package habittracker;

public class Reminder {

    private HabitManager manager;

    public Reminder(HabitManager manager) {
        this.manager = manager;
    }

    public void showTodaysReminders(User user) {
        System.out.println("\n=== Today's Reminders ===");
        boolean allDone = true;

        for (Habit h : user.getHabits()) {
            if (!h.isDoneToday()) {
                System.out.println("⏰ Don't forget: " + h.getName() + " (" + h.getDescription() + ")");
                allDone = false;
            }
        }

        if (allDone && !user.getHabits().isEmpty()) {
            System.out.println("🎉 Amazing! All habits done for today!");
        } else if (user.getHabits().isEmpty()) {
            System.out.println("No habits yet. Add some first!");
        }
        System.out.println();
    }
}