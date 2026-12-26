
import java.util.Scanner;
import java.util.Arrays;

public class StringProblems {

    // Check Anagram
    static boolean checkAnagram(String s1, String s2) {

        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();

        if (a.length != b.length) {
            return false;
        }

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }


    // Check String Rotation
    static boolean checkRotation(String s1, String s2) {

        if (s1.length() != s2.length()) {
            return false;
        }

        return (s1 + s1).contains(s2);
    }


    // First Repeating Character
    static char firstRepeating(String str) {

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    return str.charAt(i);
                }
            }
        }

        return '\0';
    }


    // First Non-Repeating Character
    static char firstNonRepeating(String str) {

        for (int i = 0; i < str.length(); i++) {

            boolean found = false;

            for (int j = 0; j < str.length(); j++) {

                if (i != j && str.charAt(i) == str.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return str.charAt(i);
            }
        }

        return '\0';
    }


    // Find Longest Word
    static String longestWord(String str) {

        String[] words = str.trim().split("\\s+");

        String longest = "";

        for (String word : words) {

            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }


    // Reverse Each Word
    static String reverseEachWord(String str) {

        String[] words = str.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (String word : words) {

            String reversed = new StringBuilder(word).reverse().toString();

            result.append(reversed).append(" ");
        }

        return result.toString().trim();
    }


    // Reverse Word Order
    static String reverseWordOrder(String str) {

        String[] words = str.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]).append(" ");
        }

        return result.toString().trim();
    }


    // Longest Common Prefix
    static String longestCommonPrefix(String[] words) {

        if (words.length == 0) {
            return "";
        }

        String prefix = words[0];

        for (int i = 1; i < words.length; i++) {

            while (!words[i].startsWith(prefix)) {

                if (prefix.isEmpty()) {
                    return "";
                }

                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }

        return prefix;
    }


    // Sort Characters
    static String sortCharacters(String str) {

        char[] arr = str.toCharArray();

        Arrays.sort(arr);

        return new String(arr);
    }


    // String Compression
    static String compressString(String str) {

        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 0; i < str.length(); i++) {

            if (i + 1 < str.length() &&
                str.charAt(i) == str.charAt(i + 1)) {

                count++;

            } else {

                result.append(str.charAt(i)).append(count);

                count = 1;
            }
        }

        return result.toString();
    }


    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== STRING PROBLEMS MENU =====");
            System.out.println("1. Check Anagram");
            System.out.println("2. Check String Rotation");
            System.out.println("3. Find First Repeating Character");
            System.out.println("4. Find First Non-Repeating Character");
            System.out.println("5. Find Longest Word");
            System.out.println("6. Reverse Each Word");
            System.out.println("7. Reverse Word Order");
            System.out.println("8. Find Longest Common Prefix");
            System.out.println("9. Sort Characters in a String");
            System.out.println("10. String Compression");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter first string: ");
                    String s1 = sc.nextLine();

                    System.out.print("Enter second string: ");
                    String s2 = sc.nextLine();

                    if (checkAnagram(s1, s2)) {
                        System.out.println("Result: Anagram");
                    } else {
                        System.out.println("Result: Not Anagram");
                    }

                    break;


                case 2:

                    System.out.print("Enter original string: ");
                    s1 = sc.nextLine();

                    System.out.print("Enter rotated string: ");
                    s2 = sc.nextLine();

                    if (checkRotation(s1, s2)) {
                        System.out.println("Result: String Rotation");
                    } else {
                        System.out.println("Result: Not a Rotation");
                    }

                    break;


                case 3:

                    System.out.print("Enter a string: ");
                    String str = sc.nextLine();

                    char ch = firstRepeating(str);

                    if (ch != '\0') {
                        System.out.println("First Repeating Character: " + ch);
                    } else {
                        System.out.println("No Repeating Character Found");
                    }

                    break;


                case 4:

                    System.out.print("Enter a string: ");
                    str = sc.nextLine();

                    ch = firstNonRepeating(str);

                    if (ch != '\0') {
                        System.out.println("First Non-Repeating Character: " + ch);
                    } else {
                        System.out.println("No Non-Repeating Character Found");
                    }

                    break;


                case 5:

                    System.out.print("Enter a sentence: ");
                    str = sc.nextLine();

                    System.out.println("Longest Word: " + longestWord(str));

                    break;


                case 6:

                    System.out.print("Enter a sentence: ");
                    str = sc.nextLine();

                    System.out.println("Result: " + reverseEachWord(str));

                    break;


                case 7:

                    System.out.print("Enter a sentence: ");
                    str = sc.nextLine();

                    System.out.println("Result: " + reverseWordOrder(str));

                    break;


                case 8:

                    System.out.print("How many words? ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    if (n <= 0) {
                        System.out.println("Please enter a positive number.");
                        break;
                    }

                    String[] words = new String[n];

                    for (int i = 0; i < n; i++) {

                        System.out.print("Enter word " + (i + 1) + ": ");
                        words[i] = sc.nextLine();
                    }

                    String prefix = longestCommonPrefix(words);

                    if (prefix.isEmpty()) {
                        System.out.println("No Common Prefix Found");
                    } else {
                        System.out.println("Longest Common Prefix: " + prefix);
                    }

                    break;


                case 9:

                    System.out.print("Enter a string: ");
                    str = sc.nextLine();

                    System.out.println("Sorted String: " + sortCharacters(str));

                    break;


                case 10:

                    System.out.print("Enter a string: ");
                    str = sc.nextLine();

                    System.out.println("Compressed String: " + compressString(str));

                    break;


                case 0:

                    System.out.println("Program Ended. Thank You!");

                    break;


                default:

                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
