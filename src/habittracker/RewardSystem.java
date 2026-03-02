package habittracker;

public class RewardSystem {

    public void givePoints(User user, int points, String reason) {
        user.addPoints(points);
        System.out.println("+" + points + " points → " + reason);
        System.out.println("Current total: " + user.getTotalPoints() + "\n");
    }

    public void showRewards(User user) {
        System.out.println("\n=== Rewards & Points ===");
        System.out.println("Total Points: " + user.getTotalPoints());

        if (user.getTotalPoints() >= 200) {
            System.out.println("→ Badge: Habit Hero 🌟");
        } else if (user.getTotalPoints() >= 100) {
            System.out.println("→ Badge: Consistency Star ★");
        } else if (user.getTotalPoints() >= 50) {
            System.out.println("→ Badge: Good Start ✦");
        } else {
            System.out.println("→ Keep going! First badge at 50 points");
        }
        System.out.println();
    }
}