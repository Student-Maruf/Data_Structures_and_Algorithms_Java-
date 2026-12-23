
import java.util.Scanner;

public class ArraySearching {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, search, position = -1;

        // Input array size
        System.out.print("Enter array size: ");
        n = sc.nextInt();

        // Input array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input element to search
        System.out.print("Enter element to search: ");
        search = sc.nextInt();

        // Search for the element
        for (int i = 0; i < n; i++) {

            if (arr[i] == search) {
                position = i;
                break;
            }
        }

        // Display search result
        if (position != -1) {
            System.out.println("Element found at position: " + (position + 1));
        } else {
            System.out.println("Element not found!");
        }

        sc.close();
    }
}
