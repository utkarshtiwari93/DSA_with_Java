import java.util.Stack;

public class reverseStack {
    public static Stack<Integer> reverse(Stack<Integer> stack) {
        Stack<Integer> tempStack = new Stack<>();
        while (!stack.isEmpty()) {
            tempStack.push(stack.pop());
        }
        return tempStack;
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Original Stack: " + stack);
        Stack<Integer> reversedStack = reverse(stack);
        System.out.println("Reversed Stack: " + reversedStack);
    }
}
