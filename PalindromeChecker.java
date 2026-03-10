// Palindrome Checker App
// UC5: Stack-Based Palindrome Checker

import java.util.Stack;

public class PalindromeChecker {

    public static void main(String[] args) {

        // String to check
        String text = "madam";

        // Create stack
        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < text.length(); i++) {
            stack.push(text.charAt(i));
        }

        boolean isPalindrome = true;

        // Pop characters and compare
        for (int i = 0; i < text.length(); i++) {
            char poppedChar = stack.pop();

            if (text.charAt(i) != poppedChar) {
                isPalindrome = false;
                break;
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println("The string \"" + text + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + text + "\" is NOT a Palindrome.");
        }
    }
}