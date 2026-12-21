class Node {
    Node next;
    Node prev;
    String url;
}

class BrowserHistory {
    Node curr;

    public BrowserHistory(String homepage) {
        curr = new Node();
        curr.url = homepage;
        curr.next = null;
        curr.prev = null;
    }

    public void visit(String url) {
        Node newNode = new Node();
        newNode.url = url;

        curr.next = newNode;
        newNode.prev = curr;

        curr = newNode;
    }

    public String back(int steps) {
        while (steps > 0 && curr.prev != null) {
            curr = curr.prev;
            steps--;
        }
        return curr.url;
    }

    public String forward(int steps) {
        while (steps > 0 && curr.next != null) {
            curr = curr.next;
            steps--;
        }
        return curr.url;
    }
}

// Main method
public class Q11 {
    public static void main(String[] args) {

        BrowserHistory browser = new BrowserHistory("leetcode.com");

        browser.visit("google.com");
        browser.visit("facebook.com");
        browser.visit("youtube.com");

        System.out.println(browser.back(1));
        System.out.println(browser.back(1));
        System.out.println(browser.forward(1));

        browser.visit("linkedin.com");

        System.out.println(browser.forward(2));
        System.out.println(browser.back(2));
        System.out.println(browser.back(7));
    }
}