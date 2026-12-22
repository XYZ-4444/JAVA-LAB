import java.util.Scanner;
import java.util.Stack;

public class RemoveDuplicates {

    static String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (!stack.isEmpty() && stack.peek() == c) {
                stack.pop();      // pair found, remove it
            } else {
                stack.push(c);    // no pair, keep the letter
            }
        }

        // the stack holds the answer, from bottom to top
        StringBuilder result = new StringBuilder();
        for (char c : stack) {
            result.append(c);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(removeDuplicates(s));
        sc.close();
    }
}