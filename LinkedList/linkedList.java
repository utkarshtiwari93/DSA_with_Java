public class linkedList {
    // inner class Node
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // head and tail
    public static Node head;
    public static Node tail;

    // Add element at first
    public void addFirst(int data) {
        Node newNode = new Node(data);  // step 1
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;  // step 2
        head = newNode;       // step 3
    }

    // Add element at last
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;   
        }
        tail.next = newNode;
        tail = newNode;
    }

    // Print linked list
    public void printList() {
        if (head== null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }


    // Add in middle 
    public void add(int idx , int data){
        if (idx==0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head ;
        int i = 0 ;

        while (i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next  = newNode;
    }
    // main
    public static void main(String args[]) {
        linkedList ll = new linkedList();
        ll.addFirst(1);
        ll.addFirst(2);

        ll.addLast(3);
        ll.addLast(4);
        ll.add(2,9);

        ll.printList();   // Output: 1 -> 2 -> 3 -> 4 -> null
    }
}
