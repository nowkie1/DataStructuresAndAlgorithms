
import java.util.Locale;

public class SpamDetector {

    private static final String[] KEYWORDS = {
            "free money",
            "winner",
            "click here",
            "claim your prize",
            "limited offer"
    };

    // Naive string matching
    public static boolean containsPattern(String text, String pattern) {
        text = text.toLowerCase(Locale.ROOT);
        pattern = pattern.toLowerCase(Locale.ROOT);

        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            int j = 0;

            while (j < pattern.length()
                    && text.charAt(i + j) == pattern.charAt(j)) {
                j++;
            }

            if (j == pattern.length()) {
                return true;
            }
        }

        return false;
    }

    public static boolean isSpam(String message) {
        for (String keyword : KEYWORDS) {
            if (containsPattern(message, keyword)) {
                return true;
            }
        }

        return false;
    }

    public static void demo() {
        System.out.println("\n--- Spam Detection ---");

        String[] messages = {
                "Hello, how are you?",
                "Congratulations, you are a WINNER!",
                "See you at university tomorrow.",
                "Click here to claim your prize!"
        };

        for (String message : messages) {
            System.out.println("Message: " + message);
            System.out.println("Result: "
                    + (isSpam(message) ? "SPAM" : "NOT SPAM"));
            System.out.println();
        }
    }
}
