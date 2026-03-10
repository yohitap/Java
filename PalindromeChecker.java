// Palindrome Checker App
// UC10: Case-Insensitive & Space-Ignored Palindrome

public class PalindromeChecker{

    public static void main(String[] args) {

        // Original string
        String text = "A man a plan a canal Panama";

        // Normalize string: remove spaces and convert to lowercase
        String normalized = text.replaceAll("\\s+", "").toLowerCase();

        // Convert to character array
        char[] chars = normalized.toCharArray();

        boolean isPalindrome = true;

        int start = 0;
        int end = chars.length - 1;

        // Compare characters
        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Print result
        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a Palindrome (ignoring spaces and case).");
        } else {
            System.out.println("\"" + text + "\" is NOT a Palindrome.");
        }
    }
}