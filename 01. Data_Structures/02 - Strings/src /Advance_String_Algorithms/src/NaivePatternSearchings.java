
import java.util.Scanner;

public class NaivePatternSearching {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String text, pattern;
        int i, j;
        boolean found = false;

        // Input text and pattern
        System.out.print("Enter the text: ");
        text = input.nextLine();

        System.out.print("Enter the pattern: ");
        pattern = input.nextLine();

        // Check empty pattern
        if (pattern.length() == 0) {
            System.out.println("Pattern cannot be empty.");
            input.close();
            return;
        }

        // Check every possible position
        for (i = 0; i <= text.length() - pattern.length(); i++) {

            // Compare characters
            for (j = 0; j < pattern.length(); j++) {

                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }

            // If all characters match
            if (j == pattern.length()) {
                System.out.println("Pattern found at index: " + i);
                found = true;
            }
        }

        // If pattern is not found
        if (!found) {
            System.out.println("Pattern not found.");
        }

        input.close();
    }
}
