
import java.util.Scanner;

public class BasicStringProblems {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String str;

        System.out.print("Enter a String: ");
        str = input.nextLine();

        int choice;

        do {

            System.out.println("\n===== BASIC STRING PROBLEMS =====");
            System.out.println("1. Check Palindrome");
            System.out.println("2. Count Vowels");
            System.out.println("3. Count Consonants");
            System.out.println("4. Count Words");
            System.out.println("5. Count Characters");
            System.out.println("6. Count Digits and Spaces");
            System.out.println("7. Character Frequency");
            System.out.println("8. Find Duplicate Characters");
            System.out.println("9. Remove Duplicate Characters");
            System.out.println("10. Remove Whitespaces");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = input.nextInt();

            switch (choice) {

                // 1. Check Palindrome
                case 1: {

                    String reverse = "";

                    for (int i = str.length() - 1; i >= 0; i--) {
                        reverse = reverse + str.charAt(i);
                    }

                    if (str.equalsIgnoreCase(reverse)) {
                        System.out.println("Palindrome String");
                    } else {
                        System.out.println("Not a Palindrome String");
                    }

                    break;
                }

                // 2. Count Vowels
                case 2: {

                    int count = 0;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = Character.toLowerCase(str.charAt(i));

                        if (ch == 'a' || ch == 'e' || ch == 'i'
                                || ch == 'o' || ch == 'u') {
                            count++;
                        }
                    }

                    System.out.println("Total Vowels: " + count);

                    break;
                }

                // 3. Count Consonants
                case 3: {

                    int count = 0;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = Character.toLowerCase(str.charAt(i));

                        if (ch >= 'a' && ch <= 'z'
                                && ch != 'a' && ch != 'e'
                                && ch != 'i' && ch != 'o'
                                && ch != 'u') {
                            count++;
                        }
                    }

                    System.out.println("Total Consonants: " + count);

                    break;
                }

                // 4. Count Words
                case 4: {

                    String words = str.trim();

                    if (words.isEmpty()) {
                        System.out.println("Total Words: 0");
                    } else {
                        String[] wordList = words.split("\\s+");
                        System.out.println("Total Words: " + wordList.length);
                    }

                    break;
                }

                // 5. Count Characters
                case 5: {

                    System.out.println("Total Characters: " + str.length());

                    break;
                }

                // 6. Count Digits and Spaces
                case 6: {

                    int digits = 0;
                    int spaces = 0;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = str.charAt(i);

                        if (ch >= '0' && ch <= '9') {
                            digits++;
                        }

                        if (ch == ' ') {
                            spaces++;
                        }
                    }

                    System.out.println("Total Digits: " + digits);
                    System.out.println("Total Spaces: " + spaces);

                    break;
                }

                // 7. Character Frequency
                case 7: {

                    for (int i = 0; i < str.length(); i++) {

                        char ch = str.charAt(i);

                        if (ch == ' ') {
                            continue;
                        }

                        boolean alreadyCounted = false;

                        for (int j = 0; j < i; j++) {
                            if (str.charAt(j) == ch) {
                                alreadyCounted = true;
                                break;
                            }
                        }

                        if (!alreadyCounted) {

                            int count = 0;

                            for (int j = 0; j < str.length(); j++) {
                                if (str.charAt(j) == ch) {
                                    count++;
                                }
                            }

                            System.out.println(ch + " = " + count);
                        }
                    }

                    break;
                }

                // 8. Find Duplicate Characters
                case 8: {

                    boolean found = false;

                    for (int i = 0; i < str.length(); i++) {

                        char ch = str.charAt(i);

                        if (ch == ' ') {
                            continue;
                        }

                        boolean alreadyCounted = false;

                        for (int j = 0; j < i; j++) {
                            if (str.charAt(j) == ch) {
                                alreadyCounted = true;
                                break;
                            }
                        }

                        if (!alreadyCounted) {

                            int count = 0;

                            for (int j = 0; j < str.length(); j++) {
                                if (str.charAt(j) == ch) {
                                    count++;
                                }
                            }

                            if (count > 1) {
                                System.out.println(ch + " = " + count);
                                found = true;
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("No Duplicate Characters Found.");
                    }

                    break;
                }

                // 9. Remove Duplicate Characters
                case 9: {

                    String result = "";

                    for (int i = 0; i < str.length(); i++) {

                        char ch = str.charAt(i);

                        if (result.indexOf(ch) == -1) {
                            result = result + ch;
                        }
                    }

                    System.out.println("After Removing Duplicates: " + result);

                    break;
                }

                // 10. Remove Whitespaces
                case 10: {

                    String result = "";

                    for (int i = 0; i < str.length(); i++) {

                        char ch = str.charAt(i);

                        if (ch != ' ') {
                            result = result + ch;
                        }
                    }

                    System.out.println("After Removing Whitespaces: " + result);

                    break;
                }

                case 0:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        input.close();
    }
}
