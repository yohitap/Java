// Palindrome Checker App
// UC13: Performance Comparison of Different Palindrome Algorithms

import java.util.*;

public class PalindromeCheckerApp{

    // Method 1: String Reverse Method
    public static boolean reverseStringCheck(String text) {
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }
        return text.equals(reversed);
    }

    // Method 2: Stack Based Method
    public static boolean stackCheck(String text) {
        Stack<Character> stack = new Stack<>();

        for (char c : text.toCharArray()) {
            stack.push(c);
        }

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    // Method 3: Deque Based Method
    public static boolean dequeCheck(String text) {
        Deque<Character> deque = new LinkedList<>();

        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String text = "racecar";

        // Reverse String Algorithm Timing
        long start1 = System.nanoTime();
        boolean r1 = reverseStringCheck(text);
        long end1 = System.nanoTime();

        // Stack Algorithm Timing
        long start2 = System.nanoTime();
        boolean r2 = stackCheck(text);
        long end2 = System.nanoTime();

        // Deque Algorithm Timing
        long start3 = System.nanoTime();
        boolean r3 = dequeCheck(text);
        long end3 = System.nanoTime();

        // Display results
        System.out.println("Input String: " + text);
        System.out.println();

        System.out.println("Reverse String Method Result: " + r1);
        System.out.println("Execution Time: " + (end1 - start1) + " ns");

        System.out.println();

        System.out.println("Stack Method Result: " + r2);
        System.out.println("Execution Time: " + (end2 - start2) + " ns");

        System.out.println();

        System.out.println("Deque Method Result: " + r3);
        System.out.println("Execution Time: " + (end3 - start3) + " ns");
    }
}