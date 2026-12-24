
import java.util.Scanner;

public class BasicStringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking two strings as input
        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        int choice;

        do {
            System.out.println("\n===== BASIC STRING OPERATIONS =====");
            System.out.println("1. String Input and Output");
            System.out.println("2. Find String Length");
            System.out.println("3. String Traversal");
            System.out.println("4. String Copying");
            System.out.println("5. String Concatenation");
            System.out.println("6. String Comparison");
            System.out.println("7. Reverse a String");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // 1. String Input and Output
                case 1:
                    System.out.println("First String: " + str1);
                    System.out.println("Second String: " + str2);
                    break;

                // 2. Find String Length
                case 2:
                    System.out.println("Length of first string: "
                            + str1.length());

                    System.out.println("Length of second string: "
                            + str2.length());
                    break;

                // 3. String Traversal
                case 3:
                    System.out.println("Characters of first string:");

                    for (int i = 0; i < str1.length(); i++) {
                        System.out.println(str1.charAt(i));
                    }
                    break;

                // 4. String Copying
                case 4:
                    String copy = new String(str1);

                    System.out.println("Copied string: " + copy);
                    break;

                // 5. String Concatenation
                case 5:
                    String combined = str1.concat(str2);

                    System.out.println("Concatenated string: "
                            + combined);
                    break;

                // 6. String Comparison
                case 6:
                    if (str1.equals(str2)) {
                        System.out.println("Both strings are equal.");
                    } else {
                        System.out.println("Strings are not equal.");
                    }
                    break;

                // 7. Reverse a String
                case 7:
                    String reversed = "";

                    for (int i = str1.length() - 1; i >= 0; i--) {
                        reversed += str1.charAt(i);
                    }

                    System.out.println("Reversed string: " + reversed);
                    break;

                // Exit
                case 0:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
