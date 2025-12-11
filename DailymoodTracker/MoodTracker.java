import java.util.ArrayList;
import java.util.Scanner;

public class MoodTracker {

    private static ArrayList<String> moods = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Daily Mood Tracker ===");
            System.out.println("1. Add Today's Mood");
            System.out.println("2. View All Moods");
            System.out.println("3. Show Most Common Mood");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    addMood(scanner);
                    break;
                case 2:
                    viewMoods();
                    break;
                case 3:
                    showMostCommonMood();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addMood(Scanner scanner) {
        System.out.print("Enter your mood for today: ");
        String mood = scanner.nextLine();
        moods.add(mood);
        System.out.println("Mood saved!");
    }

    private static void viewMoods() {
        if (moods.isEmpty()) {
            System.out.println("No moods recorded yet.");
        } else {
            System.out.println("Your Mood History:");
            for (String mood : moods) {
                System.out.println("- " + mood);
            }
        }
    }

    private static void showMostCommonMood() {
        if (moods.isEmpty()) {
            System.out.println("No mood data available.");
            return;
        }

        String mostCommon = "";
        int maxCount = 0;

        for (String mood : moods) {
            int count = 0;

            for (String m : moods) {
                if (m.equalsIgnoreCase(mood)) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mostCommon = mood;
            }
        }

        System.out.println("Most common mood: " + mostCommon + " (" + maxCount + " times)");
    }
}
