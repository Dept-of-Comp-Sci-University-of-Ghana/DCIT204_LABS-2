import java.util.Scanner;

public class PairSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompts the user for the array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // 2. Create and populate the array
        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // 3. Prompts the user for the Target Sum
        System.out.print("Enter the Target Sum: ");
        int targetSum = scanner.nextInt();

        // 4. Brute Force (Nested Loop) Search
        boolean pairFound = false;

        System.out.println("\n--- Searching for Pairs ---");
        for (int i = 0; i < numbers.length; i++) {
            // j starts at i + 1 to avoid duplicating pairs
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == targetSum) {
                    // 5. Display indices, values, and equation
                    System.out.println("Pair Found!");
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Values: " + numbers[i] + " and " + numbers[j]);
                    System.out.println("Equation: " + numbers[i] + " + " + numbers[j] + " = " + targetSum);
                    pairFound = true;
                    // Stops searching after finding the first unique pair
                    break; 
                }
            }
            if (pairFound) break;
        }

        // 6. If no pair exists, print message
        if (!pairFound) {
            System.out.println("No matching pair exists that sums up to " + targetSum + ".");
        }

        scanner.close();
    }
}
