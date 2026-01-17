public class newBT {

    
    public static class Node {
        int data;
        Node left;   
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }


    //PREORDE------
    public static void preOrder(Node root){
        if(root == null){
            return ;
        }
        System.out.print(root.data + " , ");
        preOrder(root.left);
        preOrder(root.right);
    }

    //INORDER 

    public static void inOrder(Node root){
        if(root == null){
            return ;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    //POST OEDER 
    public static void postOrder(Node root){
        if(root == null ){
            return ;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data +  " ");
    }

    // count of nodes 

    public static int countOfNodes(Node root){
        if(root ==null){
            return 0;
        }

        int leftnodes = countOfNodes(root.left);
        int rightnodes = countOfNodes(root.right);
        return leftnodes+ rightnodes +1;
    }

    //SUM OF NODES 
    public static int sumOfNodes (Node root){
        if(root == null){
            return 0;
        }

        int leftSum =  sumOfNodes(root.left);
        int rightSum = sumOfNodes(root.right);
        return leftSum + rightSum + root.data;
    }

    //HEIGHT OF TREE 

    public static int hightTree(Node root){
        if(root == null){
            return 0 ;
        }
        int leftH = hightTree(root.left);
        int rightH = hightTree(root.right);
    
        return 1+Math.max(leftH, rightH);
    }

    //DIAMETER OF A TREE 
    
    

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

        BinaryTree tree = new BinaryTree();
        Node root = BinaryTree.buildTree(nodes);
      // preOrder(root);
       // inOrder(root);

       // System.out.println("Root data: " + root.data);
       // postOrder(root);
      // System.out.println(sumOfNodes(root));
      System.out.println(hightTree(root));
    }
}
