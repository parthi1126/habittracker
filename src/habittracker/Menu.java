package habittracker;

import java.util.Scanner;

public class Menu {

    public static void showMainMenu() {
        System.out.println("What would you like to do?");
        System.out.println(" 1 → Add predefined habit");
        System.out.println(" 2 → Add custom habit");
        System.out.println(" 3 → Update habit (change description)");
        System.out.println(" 4 → Mark habit as done today");
        System.out.println(" 5 → View all habits");
        System.out.println(" 6 → Delete a habit");
        System.out.println(" 7 → Show today's reminders");
        System.out.println(" 8 → View rewards & points");
        System.out.println(" 9 → Simple progress analysis");
        System.out.println("10 → Exit");
        System.out.print("→ Choose (1-10): ");
    }

    public static int getChoice(Scanner sc, int min, int max) {
        while (true) {
            if (sc.hasNextInt()) {
                int num = sc.nextInt();
                sc.nextLine(); // consume enter
                if (num >= min && num <= max) {
                    return num;
                }
            } else {
                sc.nextLine(); // clear wrong input
            }
            System.out.print("Please enter number " + min + "-" + max + ": ");
        }
    }
}