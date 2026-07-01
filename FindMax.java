import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompts the user for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int size = scanner.nextInt();

        // Handle edge case: empty or negative sizes
        if (size <= 0) {
            System.out.println("Array size must be greater than 0.");
            scanner.close();
            return;
        }

        // 2. Create the integer array
        int[] numbers = new int[size];

        // 3. Prompts the user for each element
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element [" + i + "]: ");
            numbers[i] = scanner.nextInt();
        }

        // 4. Searches through the array for maximum value and its index
        int maxValue = numbers[0];
        int maxIndex = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maxValue) {
                maxValue = numbers[i];
                maxIndex = i;
            }
        }

        // 5. Displays the results professionally
        System.out.println("\n--- Results ---");
        System.out.println("Maximum Value: " + maxValue);
        System.out.println("Occurs at Index: " + maxIndex);

        scanner.close();
    }
}
