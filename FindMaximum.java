import java.util.Scanner;

public class FindMaximum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        while (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter a positive integer.");
            input.next();
            System.out.print("Enter the number of elements in the array: ");
        }
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be a positive integer.");
            input.close();
            return;
        }
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at index " + i + ": ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                input.next();
                System.out.print("Enter element at index " + i + ": ");
            }
            array[i] = input.nextInt();
        }

        int max = array[0];
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (array[i] > max) {
                max = array[i];
                maxIndex = i;
            }
        }

        System.out.println("----------------------------");
        System.out.println("Maximum value: " + max);
        System.out.println("Index of maximum value: " + maxIndex);

        input.close();
    }
}