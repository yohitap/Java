// Palindrome Checker App
// UC4: Character Array Based Palindrome Check

public class PalindromeChecker {

    public static void main(String[] args) {

        // String to check
        String text = "radar";

        // Convert string to character array
        char[] chars = text.toCharArray();

        // Two-pointer variables
        int start = 0;
        int end = chars.length - 1;

        boolean isPalindrome = true;

        // Compare characters using two-pointer technique
        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("The string \"" + text + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + text + "\" is NOT a Palindrome.");
        }
    }
}