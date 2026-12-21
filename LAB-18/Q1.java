import java.util.Scanner;


class ArrayStack{
    int[] arr;
    int top;


    //counstructor
    public ArrayStack(int size){
        arr = new int[size];
        top = -1;
    }

    //Check if the stack is empty
    public boolean isEmpty(){
        return top == -1;
    }

    //Push Operation
    public void push(int x){
        if(top == arr.length - 1){
            return;
        }
        top++;
        arr[top] = x;
    }

    //Pop Operation
    public int pop(){
        if(isEmpty()){
            return -1;
        }
        int x = arr[top];
        top--;
        return x;
    }

    //Peek Operation
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return arr[top];
    }
}
public class Q1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Q = sc.nextInt();

        ArrayStack stack = new ArrayStack(Q);

        for (int i = 0; i < Q; i++) {
            String operation = sc.next();

            if (operation.equals("push")) {
                int x = sc.nextInt();
                stack.push(x);
            }
            else if (operation.equals("pop")) {
                System.out.println(stack.pop());
            }
            else if (operation.equals("peek")) {
                System.out.println(stack.peek());
            }
        }

        sc.close();
    }
}