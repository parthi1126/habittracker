package habittracker;

import java.util.ArrayList;

public class User {
    private String name;
    private ArrayList<Habit> habits = new ArrayList<>();
    private int totalPoints = 0;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Habit> getHabits() {
        return habits;
    }

    public void addHabit(Habit habit) {
        habits.add(habit);
    }

    public void addPoints(int points) {
        totalPoints += points;
    }

    public int getTotalPoints() {
        return totalPoints;
    }
}