// Palindrome Checker App
// UC11: Object-Oriented Palindrome Service

import java.util.Stack;

// Service class responsible only for palindrome checking
class PalindromeChecker {

    // Encapsulated method to check palindrome
    public boolean checkPalindrome(String text) {

        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        // Compare with original string
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}

public class PalindromeCheckerApp{

    public static void main(String[] args) {

        String text = "madam";

        // Create object of service class
        PalindromeChecker checker = new PalindromeChecker();

        // Call service method
        boolean result = checker.checkPalindrome(text);

        // Print result
        if (result) {
            System.out.println("The string \"" + text + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + text + "\" is NOT a Palindrome.");
        }
    }
}