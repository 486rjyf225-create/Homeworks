import java.util.Scanner;

/**
 * Utility class for String and StringBuilder operations.
 */
public class StringUtil {

    /** Concatenates two strings. */
    public static String concat(String a, String b) {
        return a + b;
    }

    /** Concatenates two integers and a string. */
    public static String concat(int a, int b, String c) {
        return "" + a + b + c;
    }

    /** Concatenates a string, an integer, and a string. */
    public static String concat(String a, int b, String c) {
        return a + b + c;
    }

    /** Concatenates a string, two integers, and a string. */
    public static String concat(String a, int b, int c, String d) {
        return a + b + c + d;
    }

    /** Replaces spaces with a tab character and prints the result. */
    public static void printWithTab(String line) {
        if (line == null) {
            System.out.println("null");
            return;
        }
        System.out.println(line.replace(" ", "\t"));
    }

    /** Reverses the given string. */
    public static String reverse(String line) {
        if (line == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(line.length());
        for (int i = line.length() - 1; i >= 0; i--) {
            sb.append(line.charAt(i));
        }
        return sb.toString();
    }

    /** Counts how many times token appears in line. */
    public static int countSubString(String line, String token) {
        if (line == null || token == null || token.isEmpty()) {
            return 0;
        }

        int count = 0;
        int index = 0;

        while ((index = line.indexOf(token, index)) != -1) {
            count++;
            index += token.length();
        }

        return count;
    }

    /** Converts a string to uppercase using String. */
    public static String toUpperCaseString(String line) {
        if (line == null) {
            return null;
        }
        return line.toUpperCase();
    }

    /** Converts a string to uppercase using StringBuilder. */
    public static StringBuilder toUpperCaseBuilder(String line) {
        if (line == null) {
            return null;
        }
        StringBuilder result = new StringBuilder(line);
        for (int i = 0; i < result.length(); i++) {
            result.setCharAt(i, Character.toUpperCase(result.charAt(i)));
        }
        return result;
    }

    /** Reads a line from input and pads it with '*' up to length 20. */
    public static void readAndFill(Scanner scanner) {
        System.out.println("Enter a string:");
        StringBuilder sb = new StringBuilder(scanner.nextLine());
        while (sb.length() < 20) {
            sb.append('*');
        }
        System.out.println(sb.toString());
    }

    /** Removes all 'a' characters using String. */
    public static String removeA(String line) {
        if (line == null) {
            return null;
        }
        return line.replace("a", "");
    }

    /** Removes all 'a' characters using StringBuilder. */
    public static StringBuilder removeABuilder(String line) {
        if (line == null) {
            return null;
        }
        StringBuilder result = new StringBuilder(line);
        for (int i = result.length() - 1; i >= 0; i--) {
            if (result.charAt(i) == 'a') {
                result.deleteCharAt(i);
            }
        }
        return result;
    }

    /** Replaces all 'a' characters with '*'. */
    public static String replaceA(String line) {
        if (line == null) {
            return null;
        }
        return line.replace('a', '*');
    }

    /** Finds the longest space-separated word. */
    public static String longestWord(String line) {
        if (line == null || line.isEmpty()) {
            return "";
        }
        String[] words = line.split(" ");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        return longest;
    }

    /** Returns the index of the first occurrence of character c. */
    public static int findCharacter(String line, char c) {
        if (line == null) {
            return -1;
        }
        return line.indexOf(c);
    }

    /** Prints substring from index 0 to n inclusive using String. */
    public static void printSubLine(String line, int n) {
        if (line != null && n >= 0 && n < line.length()) {
            System.out.println(line.substring(0, n + 1));
        }
    }

    /** Prints substring from index 0 to n inclusive using StringBuilder. */
    public static void printSubLine(StringBuilder line, int n) {
        if (line != null && n >= 0 && n < line.length()) {
            System.out.println(line.substring(0, n + 1));
        }
    }

    /** Checks that the string is not null and not empty. */
    public static boolean isNotEmpty(String line) {
        return line != null && !line.isEmpty();
    }

    /** Splits line by comma and returns the longest part. */
    public static String longestPart(String line) {
        if (line == null || line.isEmpty()) {
            return "";
        }
        String[] parts = line.split(",");
        String longest = "";

        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.length() > longest.length()) {
                longest = trimmed;
            }
        }

        return longest;
    }

    /** Runs sample checks for all methods. */
    public static void main(String[] args) {
        String text = "We are living in an yellow submarine. We don't  have anything";

        System.out.println("1.1 " + concat("hello", "world"));
        System.out.println("1.2 " + concat(1, 2, "hello"));
        System.out.println("1.3 " + concat("1", 2, "hello"));
        System.out.println("1.4 " + concat("hello", 1, 2, "world"));

        System.out.println("\n2.");
        printWithTab("We are living in");

        System.out.println("\n3. " + reverse("sample"));

        System.out.println("\n4. " + countSubString(text, "in"));

        System.out.println("\n5. " + toUpperCaseString("hello world"));
        System.out.println("5. " + toUpperCaseBuilder("hello world"));

        System.out.println("\n6.");
        Scanner scanner = new Scanner(System.in);
        readAndFill(scanner);

        System.out.println("\n7. " + removeA(text));
        System.out.println("7. " + removeABuilder(text));

        System.out.println("\n8. " + replaceA(text));

        System.out.println("\n9. " + longestWord(text));

        System.out.println("\n10. " + findCharacter(text, 'a'));

        System.out.println("\n11.");
        printSubLine("Hello world", 4);
        printSubLine(new StringBuilder("Hello world"), 4);

        System.out.println("\n12. " + isNotEmpty("Hello"));

        System.out.println("\n13. " + longestPart(
                "We, are, living, in an, yellow, submarine, We don't,  have anything"
        ));
    }
}



