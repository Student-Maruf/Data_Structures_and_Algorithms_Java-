
import java.util.Scanner;

public class ArrayTraversal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] arr = new int[100];
        int n;

        // Take array size
        System.out.print("Enter array size: ");
        n = input.nextInt();

        // Check array size
        if (n <= 0 || n > 100) {
            System.out.println("Invalid array size!");
            input.close();
            return;
        }

        // Take array elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        // Traverse and display array elements
        System.out.print("Array elements: ");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        input.close();
    }
}
