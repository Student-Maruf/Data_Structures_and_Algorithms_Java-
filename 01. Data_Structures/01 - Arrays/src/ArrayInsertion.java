
import java.util.Scanner;

public class ArrayInsertion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, element, position;

        // Input array size
        System.out.print("Enter array size: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input new element and position
        System.out.print("Enter element to insert: ");
        element = sc.nextInt();

        System.out.print("Enter position: ");
        position = sc.nextInt();

        // Shift elements to the right
        for (int i = n; i >= position; i--) {
            arr[i] = arr[i - 1];
        }

        // Insert new element
        arr[position - 1] = element;

        n++;

        // Display updated array
        System.out.println("Array after insertion:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
