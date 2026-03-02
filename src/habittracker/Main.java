package habittracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=====================================");
        System.out.println("   HEALTHY HABIT TRACKER  (beginner)");
        System.out.println("=====================================\n");

        // Step 1: Add user (very simple - just name)
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine().trim();
        User user = new User(userName);
        System.out.println("Welcome " + user.getName() + "! Let's build good habits.\n");

        HabitManager habitManager = new HabitManager();
        RewardSystem reward = new RewardSystem();
        Reminder reminder = new Reminder(habitManager);

        while (true) {
            Menu.showMainMenu();
            int choice = Menu.getChoice(scanner, 1, 11);

            if (choice == 1) {
                habitManager.addPredefinedHabit(scanner, user, reward);
            }
            else if (choice == 2) {
                habitManager.addCustomHabit(scanner, user, reward);
            }
            else if (choice == 3) {
                habitManager.updateHabit(scanner, user);
            }
            else if (choice == 4) {
                habitManager.markHabitDone(scanner, user, reward);
            }
            else if (choice == 5) {
                habitManager.viewAllHabits(user);
            }
            else if (choice == 6) {
                habitManager.deleteHabit(scanner, user);
            }
            else if (choice == 7) {
                reminder.showTodaysReminders(user);
            }
            else if (choice == 8) {
                reward.showRewards(user);
            }
            else if (choice == 9) {
                habitManager.showSimpleAnalysis(user);
            }
            else if (choice == 10) {
                System.out.println("\nThank you " + user.getName() + "! See you tomorrow! 🌱");
                break;
            }
            else {
                System.out.println("Invalid choice. Try again.\n");
            }
        }

        scanner.close();
    }
}