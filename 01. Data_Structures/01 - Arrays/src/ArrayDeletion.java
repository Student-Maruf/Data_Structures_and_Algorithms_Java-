
import java.util.Scanner;

public class ArrayDeletion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, position;

        // Input array size
        System.out.print("Enter array size: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input deletion position
        System.out.print("Enter position to delete: ");
        position = sc.nextInt();

        // Check position
        if (position < 1 || position > n) {
            System.out.println("Invalid position!");
        } else {

            // Shift elements to the left
            for (int i = position - 1; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }

            // Decrease array size
            n--;

            // Display updated array
            System.out.println("Array after deletion:");

            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
