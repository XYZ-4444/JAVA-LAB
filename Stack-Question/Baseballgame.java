import java.util.Scanner;
import java.util.Stack;

public class Baseballgame {

    static int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();

        for (String op : operations) {
            if (op.equals("C")) {
                stack.pop();                      // remove previous score
            } else if (op.equals("D")) {
                stack.push(2 * stack.peek());     // double previous score
            } else if (op.equals("+")) {
                int top = stack.pop();
                int sum = top + stack.peek();     // add last two scores
                stack.push(top);                  // put the top back
                stack.push(sum);
            } else {
                stack.push(Integer.parseInt(op)); // a normal number
            }
        }

        int total = 0;
        for (int score : stack) {
            total += score;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        String[] operations = new String[n];
        for (int i = 0; i < n; i++) {
            operations[i] = sc.next();
        }

        System.out.println(calPoints(operations));
        sc.close();
    }
}