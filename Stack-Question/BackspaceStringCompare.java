import java.util.Scanner;

public class BackspaceStringCompare {

    static String process(String str) {
        StringBuilder sb = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (c != '#') {
                sb.append(c);                  // type the character
            } else if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);  // backspace
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();

        System.out.println(process(s).equals(process(t)));
    }
}