// Palindrome Checker App
// UC9: Recursive Palindrome Checker

public class PalindromeChecker{

    // Recursive method to check palindrome
    public static boolean isPalindrome(String text, int start, int end) {

        // Base condition: if pointers cross or meet
        if (start >= end) {
            return true;
        }

        // If characters do not match
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        // Recursive call for next characters
        return isPalindrome(text, start + 1, end - 1);
    }

    public static void main(String[] args) {

        // String to check
        String text = "madam";

        // Call recursive function
        boolean result = isPalindrome(text, 0, text.length() - 1);

        // Print result
        if (result) {
            System.out.println("The string \"" + text + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + text + "\" is NOT a Palindrome.");
        }
    }
}