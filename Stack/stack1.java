import java.util.ArrayList;
import java.util.Stack;
import java.util.*;

public class stack1 {
    // static class Node {
    //     int data;
    //     Node next;

    //     public Node(int data) {
    //         this.data = data;
    //         this.next = null;
    //     }
    // }
    // static class stack {
    //     static Node head = null;

    //     //is empty check
    //     public boolean isEmpty() {
    //         return head == null;
    //     }

    //     // push operation

    //     public void push(int data) {
    //          Node newNode = new Node(data);
    //         if (isEmpty()) {
    //             head = newNode;
    //             return;
    //         }
           
    //         newNode.next = head;
    //         head = newNode;
    //     }

    //     // pop operation
    //     public int pop() {
    //         if (isEmpty()) {
    //             return -1;
    //         }
    //         int top = head.data;
    //         head = head.next;
    //         return top;
    //     }

    //     // peek operation
    //     public int peek() {
    //         if (isEmpty()) {
    //             return -1;
    //         }
    //         return head.data;
    //     }
    // }

    public static void main(String args[]) {
        Stack<Integer> s = new Stack<>();
       //  stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}

        // }

        // public boolean isEmpty(){
        //     return list.size() == 0;
        // }
        
        // public void push(int data){
        //     list.add(data);
        // }
        
        // public int pop(){
        //     if(isEmpty()){
        //         return -1;
        //     }
        //     int top = list.get(list.size()-1);
        //     list.remove(list.size()-1);
        //     return top;
        // }
        
        // public int peek(){
        //      if(isEmpty()){
        //         return -1;
        //     }
        //     return list.get(list.size()-1);
        // }
//     }

//     public static void main (String args []){
//         stack s = new stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         while (!s.isEmpty()) {
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }
        
