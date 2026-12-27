
import java.util.Scanner;

public class StringFunctions {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String str1, str2;
        int choice;

        do {

            System.out.println("\n====== STRING FUNCTIONS ======");
            System.out.println("1. Find String Length (length)");
            System.out.println("2. Copy String (String Assignment)");
            System.out.println("3. Join Strings (concat)");
            System.out.println("4. Compare Strings (equals)");
            System.out.println("5. Find Character (indexOf)");
            System.out.println("6. Find Substring (indexOf)");
            System.out.println("7. Split String (split)");
            System.out.println("0. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // 1. Find String Length
                case 1:

                    System.out.print("Enter a string: ");
                    str1 = input.nextLine();

                    System.out.println("String Length: " + str1.length());
                    break;

                // 2. Copy String
                case 2:

                    System.out.print("Enter a string: ");
                    str1 = input.nextLine();

                    String copy = new String(str1);

                    System.out.println("Original String: " + str1);
                    System.out.println("Copied String: " + copy);
                    break;

                // 3. Join Strings
                case 3:

                    System.out.print("Enter first string: ");
                    str1 = input.nextLine();

                    System.out.print("Enter second string: ");
                    str2 = input.nextLine();

                    String combined = str1.concat(str2);

                    System.out.println("Combined String: " + combined);
                    break;

                // 4. Compare Strings
                case 4:

                    System.out.print("Enter first string: ");
                    str1 = input.nextLine();

                    System.out.print("Enter second string: ");
                    str2 = input.nextLine();

                    if (str1.equals(str2)) {
                        System.out.println("Both strings are equal.");
                    }
                    else if (str1.compareTo(str2) < 0) {
                        System.out.println("First string is smaller.");
                    }
                    else {
                        System.out.println("First string is greater.");
                    }
                    break;

                // 5. Find Character
                case 5:

                    System.out.print("Enter a string: ");
                    str1 = input.nextLine();

                    System.out.print("Enter a character: ");
                    char ch = input.nextLine().charAt(0);

                    int charIndex = str1.indexOf(ch);

                    if (charIndex != -1) {
                        System.out.println("Character found at index: " + charIndex);
                    }
                    else {
                        System.out.println("Character not found.");
                    }
                    break;

                // 6. Find Substring
                case 6:

                    System.out.print("Enter a string: ");
                    str1 = input.nextLine();

                    System.out.print("Enter substring: ");
                    str2 = input.nextLine();

                    int subIndex = str1.indexOf(str2);

                    if (subIndex != -1) {
                        System.out.println("Substring found at index: " + subIndex);
                    }
                    else {
                        System.out.println("Substring not found.");
                    }
                    break;

                // 7. Split String
                case 7:

                    System.out.print("Enter words separated by spaces: ");
                    str1 = input.nextLine();

                    String[] words = str1.split("\\s+");

                    System.out.println("Individual Words:");

                    for (String word : words) {
                        System.out.println(word);
                    }
                    break;

                case 0:

                    System.out.println("Program terminated.");
                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
