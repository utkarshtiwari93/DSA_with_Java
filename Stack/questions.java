import java.util.*;

public class questions {
    // push at bottom of stack
    public static void pushButtom(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        int top = s.pop();

        pushButtom(s, data);

        s.push(top);

    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(5);
        s.push(10);
        s.push(15);
        System.out.println("Original Stack: " + s);
        pushButtom(s, 20);
        System.out.println("After pushing 40 at bottom: " + s);
        System.out.println(s.peek());
        
    }
}
