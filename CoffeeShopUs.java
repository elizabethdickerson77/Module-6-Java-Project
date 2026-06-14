import java.util.InputMismatchException;
import java.util.Scanner;

public class CoffeeShopUs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "dark roast coffee",
            "medium roast coffee",
            "light roast coffee",
            "french vanilla coffee",
            "caramel coffee"
        };

        int[] ratings = new int[questions.length];
        int sum = 0;

        System.out.println("Welcome to the Coffee Shop Us Survey!");
        System.out.println("Please rate each coffee: (1 - Poor, 2 - Fair, 3 - Good, 4 - Excellent, 5 - Outstanding)\n");

        for (int i = 0; i < questions.length; i++) {
            boolean validRating = false;

            while (!validRating) {
                System.out.print("What is your rating of the " + questions[i] + "? ");
                
                try {
                    ratings[i] = scanner.nextInt();

                    // Ensure rating is within the 5-point Likert scale bounds
                    if (ratings[i] < 1 || ratings[i] > 5) {
                        System.out.println("Invalid input. Please enter a number strictly between 1 and 5.");
                    } else {
                        sum += ratings[i];
                        validRating = true;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid integer (1-5).");
                    scanner.next(); // Clear the invalid input from the scanner buffer
                }
            }
        }

        System.out.println("\n--- Survey Results ---");
        for (int i = 0; i < questions.length; i++) {
            // Display stars equal to rating
            String stars = "*".repeat(ratings[i]);
            System.out.println(questions[i] + ": " + stars + " (" + ratings[i] + ")");
        }

        // Calculate and display average
        double average = (double) sum / questions.length;
        System.out.printf("\nAverage score: %.2f\n", average);

        scanner.close();
    }
} 
