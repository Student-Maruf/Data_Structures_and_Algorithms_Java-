
import java.util.Scanner;

public class KMPStringMatching {

    // Create LPS array
    public static void computeLPS(String pattern, int[] lps) {

        int len = 0;
        int i = 1;

        lps[0] = 0;

        while (i < pattern.length()) {

            if (pattern.charAt(i) == pattern.charAt(len)) {

                len++;
                lps[i] = len;
                i++;

            } else {

                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    // Search pattern in the main string
    public static void KMPSearch(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        int[] lps = new int[m];

        computeLPS(pattern, lps);

        int i = 0;
        int j = 0;
        boolean found = false;

        // Display LPS array
        System.out.print("\nLPS Array: ");

        for (int k = 0; k < m; k++) {
            System.out.print(lps[k] + " ");
        }

        // Search for the pattern
        System.out.print("\n\nPattern found at index: ");

        while (i < n) {

            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {

                System.out.print((i - j) + " ");

                found = true;

                j = lps[j - 1];

            } else if (i < n &&
                       text.charAt(i) != pattern.charAt(j)) {

                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        if (!found) {
            System.out.print("Pattern Not Found!");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String text;
        String pattern;

        // Take string input
        System.out.print("Enter the main string: ");
        text = input.nextLine();

        System.out.print("Enter the pattern string: ");
        pattern = input.nextLine();

        // Check empty pattern
        if (pattern.isEmpty()) {
            System.out.println("Pattern cannot be empty!");
        } else {
            KMPSearch(text, pattern);
        }

        input.close();
    }
}
