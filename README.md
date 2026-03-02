# Habit Tracker Application

A console-based Java application to help users build and track healthy habits with a reward system.

## Features

- **Predefined Habits**: Quick-add common habits (drink water, walk, meditate, sleep, healthy breakfast)
- **Custom Habits**: Create personalized habits with custom names and descriptions
- **Daily Tracking**: Mark habits as complete and track completion history
- **Reward System**: Earn points for completing habits and unlock badges
- **Reminders**: View pending habits for the day
- **Progress Analysis**: Track total completions and points earned
- **Habit Management**: Update descriptions or delete habits

## How to Run

### Compile
```bash
javac -d . src/habittracker/*.java
```

### Run
```bash
java habittracker.Main
```

## Project Structure

```
java_learning/
├── src/
│   └── habittracker/
│       ├── Main.java
│       ├── User.java
│       ├── Habit.java
│       ├── HabitManager.java
│       ├── RewardSystem.java
│       ├── Reminder.java
│       └── Menu.java
└── habittracker/          (compiled .class files)
```

## Class Diagram

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                                   Main                                      │
├─────────────────────────────────────────────────────────────────────────────┤
│ + main(String[] args) : void                                                │
└─────────────────────────────────────────────────────────────────────────────┘
                    │
                    │ creates and uses
                    ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                                   User                                      │
├─────────────────────────────────────────────────────────────────────────────┤
│ - name : String                                                             │
│ - habits : ArrayList<Habit>                                                 │
│ - totalPoints : int                                                         │
├─────────────────────────────────────────────────────────────────────────────┤
│ + User(String name)                                                         │
│ + getName() : String                                                        │
│ + getHabits() : ArrayList<Habit>                                            │
│ + addHabit(Habit habit) : void                                              │
│ + addPoints(int points) : void                                              │
│ + getTotalPoints() : int                                                    │
└─────────────────────────────────────────────────────────────────────────────┘
                    │
                    │ has many (1 to *)
                    ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                                  Habit                                      │
├─────────────────────────────────────────────────────────────────────────────┤
│ - name : String                                                             │
│ - description : String                                                      │
│ - doneToday : boolean                                                       │
│ - timesCompleted : int                                                      │
│ - lastCompleted : LocalDate                                                 │
├─────────────────────────────────────────────────────────────────────────────┤
│ + Habit(String name, String description)                                    │
│ + getName() : String                                                        │
│ + getDescription() : String                                                 │
│ + setDescription(String newDesc) : void                                     │
│ + isDoneToday() : boolean                                                   │
│ + markDone() : void                                                         │
│ + getTimesCompleted() : int                                                 │
│ + toString() : String                                                       │
└─────────────────────────────────────────────────────────────────────────────┘


┌─────────────────────────────────────────────────────────────────────────────┐
│                              HabitManager                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│ + addPredefinedHabit(Scanner sc, User user, RewardSystem reward) : void    │
│ + addCustomHabit(Scanner sc, User user, RewardSystem reward) : void        │
│ + updateHabit(Scanner sc, User user) : void                                 │
│ + markHabitDone(Scanner sc, User user, RewardSystem reward) : void         │
│ + viewAllHabits(User user) : void                                           │
│ + deleteHabit(Scanner sc, User user) : void                                 │
│ + showSimpleAnalysis(User user) : void                                      │
└─────────────────────────────────────────────────────────────────────────────┘
                    │
                    │ uses
                    ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                              RewardSystem                                   │
├─────────────────────────────────────────────────────────────────────────────┤
│ + givePoints(User user, int points, String reason) : void                  │
│ + showRewards(User user) : void                                             │
└─────────────────────────────────────────────────────────────────────────────┘


┌─────────────────────────────────────────────────────────────────────────────┐
│                                Reminder                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│ - manager : HabitManager                                                    │
├─────────────────────────────────────────────────────────────────────────────┤
│ + Reminder(HabitManager manager)                                            │
│ + showTodaysReminders(User user) : void                                     │
└─────────────────────────────────────────────────────────────────────────────┘
                    │
                    │ has a (composition)
                    ▼
              HabitManager


┌─────────────────────────────────────────────────────────────────────────────┐
│                                  Menu                                       │
├─────────────────────────────────────────────────────────────────────────────┤
│ + showMainMenu() : void                                                     │
│ + getChoice(Scanner sc, int min, int max) : int                             │
└─────────────────────────────────────────────────────────────────────────────┘
```

## Class Relationships

1. **Main → User**: Creates and manages user instance
2. **Main → HabitManager**: Uses for habit operations
3. **Main → RewardSystem**: Uses for points and rewards
4. **Main → Reminder**: Uses for showing reminders
5. **Main → Menu**: Uses for UI display
6. **User → Habit**: Composition (1 to many)
7. **HabitManager → User**: Dependency
8. **HabitManager → RewardSystem**: Dependency
9. **Reminder → HabitManager**: Composition
10. **RewardSystem → User**: Dependency

## Classes Overview

### Main
Entry point that orchestrates the application flow and user interactions.

### User
Represents a user with name, habits list, and total points.

### Habit
Represents a single habit with tracking capabilities (completion status, count, last completed date).

### HabitManager
Handles all habit-related operations (add, update, delete, mark done, view, analyze).

### RewardSystem
Manages points and badges based on user achievements.

### Reminder
Shows pending habits for the day.

### Menu
Utility class for displaying menu and getting user input.

## Design Patterns

- **Single Responsibility Principle**: Each class has one clear purpose
- **Composition**: User contains Habits, Reminder contains HabitManager
- **Dependency Injection**: Methods receive dependencies as parameters

## Reward Tiers

- **Good Start ✦**: 50+ points
- **Consistency Star ★**: 100+ points
- **Habit Hero 🌟**: 200+ points

## Points System

- Add predefined habit: 15 points
- Add custom habit: 20 points
- Complete a habit: 25 points
