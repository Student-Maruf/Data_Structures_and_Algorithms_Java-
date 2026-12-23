
import java.util.Scanner;

public class ArrayReversing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];
        int n, temp;

        // Input array size
        System.out.print("Enter array size: ");
        n = sc.nextInt();

        // Check array size
        if (n <= 0 || n > 100) {
            System.out.println("Invalid array size!");
            sc.close();
            return;
        }

        // Input array elements
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Reverse the array
        for (int i = 0; i < n / 2; i++) {

            temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        // Display reversed array
        System.out.println("Array after reversing:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        sc.close();
    }
}
