
import java.util.Scanner;

public class RabinKarp {

    static final int BASE = 256;
    static final int PRIME = 101;

    // Search for the pattern in the text
    public static void search(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        int patternHash = 0;
        int textHash = 0;
        int h = 1;

        boolean found = false;

        // Calculate BASE^(m-1) % PRIME
        for (int i = 0; i < m - 1; i++) {
            h = (h * BASE) % PRIME;
        }

        // Calculate initial hash values
        for (int i = 0; i < m; i++) {
            patternHash = (BASE * patternHash + pattern.charAt(i)) % PRIME;
            textHash = (BASE * textHash + text.charAt(i)) % PRIME;
        }

        // Check each possible position in the text
        for (int i = 0; i <= n - m; i++) {

            // Compare hash values
            if (patternHash == textHash) {

                boolean match = true;

                // Check actual characters
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    System.out.println("Pattern found at index: " + i);
                    found = true;
                }
            }

            // Calculate hash for the next window
            if (i < n - m) {

                textHash = (BASE * (textHash - text.charAt(i) * h)
                        + text.charAt(i + m)) % PRIME;

                // Keep hash value positive
                if (textHash < 0) {
                    textHash += PRIME;
                }
            }
        }

        if (!found) {
            System.out.println("Pattern not found!");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take text and pattern input
        System.out.print("Enter the main string: ");
        String text = input.nextLine();

        System.out.print("Enter the pattern string: ");
        String pattern = input.nextLine();

        // Check pattern validity
        if (pattern.isEmpty()) {
            System.out.println("Pattern cannot be empty!");
        }
        else if (pattern.length() > text.length()) {
            System.out.println("Pattern not found!");
        }
        else {
            search(text, pattern);
        }

        input.close();
    }
}
