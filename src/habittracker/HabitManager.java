package habittracker;

import java.util.Scanner;

public class HabitManager {

    public void addPredefinedHabit(Scanner sc, User user, RewardSystem reward) {
        System.out.println("\nChoose a habit to add:");
        System.out.println("1. Drink 8 glasses of water");
        System.out.println("2. Walk 30 minutes");
        System.out.println("3. Meditate 10 minutes");
        System.out.println("4. Sleep 7+ hours");
        System.out.println("5. Eat healthy breakfast");

        int ch = Menu.getChoice(sc, 1, 5);
        String name = "";
        String desc = "";

        switch (ch) {
            case 1: name = "Drink Water"; desc = "8 glasses"; break;
            case 2: name = "Walk"; desc = "30 minutes"; break;
            case 3: name = "Meditate"; desc = "10 minutes"; break;
            case 4: name = "Sleep Early"; desc = "7+ hours"; break;
            case 5: name = "Healthy Breakfast"; desc = "Nutritious meal"; break;
        }

        Habit habit = new Habit(name, desc);
        user.addHabit(habit);
        System.out.println("→ Added: " + name + "\n");
        reward.givePoints(user, 15, "Added new habit");
    }

    public void addCustomHabit(Scanner sc, User user, RewardSystem reward) {
        System.out.print("\nEnter habit name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter description: ");
        String desc = sc.nextLine().trim();

        Habit habit = new Habit(name, desc);
        user.addHabit(habit);
        System.out.println("→ Custom habit added!\n");
        reward.givePoints(user, 20, "Created custom habit");
    }

    public void updateHabit(Scanner sc, User user) {
        viewAllHabits(user);
        if (user.getHabits().isEmpty()) return;

        System.out.print("\nEnter habit number to update: ");
        int idx = Menu.getChoice(sc, 1, user.getHabits().size()) - 1;

        Habit h = user.getHabits().get(idx);
        System.out.print("New description (or press enter to keep): ");
        String newDesc = sc.nextLine().trim();

        if (!newDesc.isEmpty()) {
            h.setDescription(newDesc);
            System.out.println("Description updated!\n");
        } else {
            System.out.println("No change.\n");
        }
    }

    public void markHabitDone(Scanner sc, User user, RewardSystem reward) {
        viewAllHabits(user);
        if (user.getHabits().isEmpty()) return;

        System.out.print("\nEnter habit number you completed: ");
        int idx = Menu.getChoice(sc, 1, user.getHabits().size()) - 1;

        Habit h = user.getHabits().get(idx);
        if (h.isDoneToday()) {
            System.out.println("→ You already marked this today!\n");
        } else {
            h.markDone();
            System.out.println("Great job! " + h.getName() + " completed today ✓\n");
            reward.givePoints(user, 25, h.getName() + " completed");
        }
    }

    public void viewAllHabits(User user) {
        System.out.println("\nYour Habits:");
        if (user.getHabits().isEmpty()) {
            System.out.println("  (no habits yet — add some!)");
            return;
        }
        int i = 1;
        for (Habit h : user.getHabits()) {
            System.out.println(i + ") " + h);
            i++;
        }
        System.out.println();
    }

    public void deleteHabit(Scanner sc, User user) {
        viewAllHabits(user);
        if (user.getHabits().isEmpty()) return;

        System.out.print("Enter habit number to DELETE: ");
        int idx = Menu.getChoice(sc, 1, user.getHabits().size()) - 1;

        String removed = user.getHabits().get(idx).getName();
        user.getHabits().remove(idx);
        System.out.println("→ Deleted: " + removed + "\n");
    }

    public void showSimpleAnalysis(User user) {
        System.out.println("\n=== Simple Progress Analysis ===");
        if (user.getHabits().isEmpty()) {
            System.out.println("No habits yet.\n");
            return;
        }

        int totalDone = 0;
        for (Habit h : user.getHabits()) {
            totalDone += h.getTimesCompleted();
            System.out.println("• " + h.getName() + " → done " + h.getTimesCompleted() + " times");
        }
        System.out.println("\nTotal completions: " + totalDone);
        System.out.println("Total points: " + user.getTotalPoints() + "\n");
    }
}