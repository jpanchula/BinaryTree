import java.util.ArrayList;

/**
 * An Integer Binary Search Tree
 * @author: Jacob Panchula
 * @version: 12/10/25
 */

public class BST {
    private BSTNode root;

    public BSTNode getRoot() {
        return this.root;
    }

    public void setRoot(BSTNode root) {
        this.root = root;
    }

    /**
     * Sets up a binary search tree
     * with some default values
     */
    public void setupTestData() {
        this.root = new BSTNode(10);
        this.root.setLeft(new BSTNode(5));
        this.root.setRight(new BSTNode((15)));
        this.root.getLeft().setLeft(new BSTNode(3));
        this.root.getLeft().setRight(new BSTNode(9));
    }

    /**
     * Prints the provided ArrayList of nodes
     * in the form node1-node2-node3
     * @param nodes ArrayList of BSTNodes
     */
    public static void printNodes(ArrayList<BSTNode> nodes) {
        for(int i=0; i<nodes.size()-1; i++) {
            System.out.print(nodes.get(i) + "-");
        }
        System.out.println(nodes.get(nodes.size()-1));
    }

    /**
     * A function that searches for a value in the tree
     * @param val integer value to search for
     * @return true if val is in the tree, false otherwise
     */
    public boolean search(int val) {
        return search(this.root, val);
    }

    // Search recursive helper function
    public boolean search(BSTNode node, int val) {
        // Base cases
        if (node == null) {
            return false;
        }
        if (node.getVal() == val) {
            return true;
        }
        // If the node's value is greater than the target
        if (node.getVal() > val) {
            // Call search on the left child
            return search(node.getLeft(), val);
        }
        // Call search on the right child
        return search(node.getRight(), val);
    }

    /**
     * @return ArrayList of BSTNodes in inorder
     */
    public ArrayList<BSTNode> getInorder() {
        return getInorder(this.root);
    }

    // Inorder recursive helper function
    public ArrayList<BSTNode> getInorder(BSTNode node) {
        // Declare an ArrayList to store nodes
        ArrayList<BSTNode> nodes = new ArrayList<>();
        // Base case
        if (node == null) {
            return nodes;
        }
        // Add the returned list of nodes from the left child to nodes
        nodes.addAll(getInorder(node.getLeft()));
        // Add self to nodes
        nodes.add(node);
        // Add the returned list of nodes from the right child to nodes
        nodes.addAll(getInorder(node.getRight()));

        return nodes;
    }

    /**
     * @return ArrayList of BSTNodes in preorder
     */
    public ArrayList<BSTNode> getPreorder() {
        return getPreorder(this.root);
    }

    // Preorder recursive helper function
    public ArrayList<BSTNode> getPreorder(BSTNode node) {
        // Declare an ArrayList to store nodes
        ArrayList<BSTNode> nodes = new ArrayList<>();
        // Base case
        if (node == null) {
            return nodes;
        }
        // Add self to nodes
        nodes.add(node);
        // Add the returned list of nodes from the left child and then the right child to nodes
        nodes.addAll(getPreorder(node.getLeft()));
        nodes.addAll(getPreorder(node.getRight()));

        return nodes;
    }

    /**
     * @return ArrayList of BSTNodes in postorder
     */
    public ArrayList<BSTNode> getPostorder() {
        return getPostorder(this.root);
    }

    // Postorder recursive helper function
    public ArrayList<BSTNode> getPostorder(BSTNode node) {
        // Declare an ArrayList to store nodes
        ArrayList<BSTNode> nodes = new ArrayList<>();
        // Base case
        if (node == null) {
            return nodes;
        }
        // Add the returned list of nodes from the left child and then the right child to nodes
        nodes.addAll(getPostorder(node.getLeft()));
        nodes.addAll(getPostorder(node.getRight()));
        // Add self to nodes
        nodes.add(node);

        return nodes;
    }

    /**
     * Inserts the given integer value to the tree
     * if it does not already exist. Modifies the
     * root instance variable to be the root of the new modified tree.
     * @param val The value ot insert
     */
    public void insert(int val) {
        // If the value is already in the tree, do nothing
        if (search(val))
            return;
        insert(this.root, val);
    }

    // Insert recursive helper function
    public void insert(BSTNode node, int val) {
        // If the node's value is greater than the target
        if (node.getVal() > val) {
            // If the left child is null
            if (node.getLeft() == null) {
                // Insert the target value into the tree as the left child
                node.setLeft(new BSTNode(val));
            }
            else {
                // Call insert on the left child
                insert(node.getLeft(), val);
            }
        }
        // If the node's value is less than the target
        else if (node.getVal() < val) {
            // If the right child is null
            if (node.getRight() == null) {
                // Insert the target value into the tree as the right child
                node.setRight(new BSTNode(val));
            }
            else {
                // Call insert on the right child
                insert(node.getRight(), val);
            }
        }
    }

    /**
     * Determines if the current BST is
     * a valid BST.
     * @return true if valid false otherwise
     */
    public boolean isValidBST() {
        // Get the inorder arrangement of the tree
        ArrayList<BSTNode> nodes = getInorder();
        // Declare lastVal as the minimum integer value
        int lastVal = Integer.MIN_VALUE;
        // For each node in the inorder list of nodes
        for (BSTNode node : nodes) {
            // If the node's value is less than the last value
            if (node.getVal() <= lastVal) {
                // The tree is invalid, so return false
                return false;
            }
            // Set the new last value as the current node's value
            lastVal = node.getVal();
        }
        return true;
    }

    public static void main(String[] args) {
        // Tree to help you test your code
        BST tree = new BST();
        tree.setupTestData();

        System.out.println("\nSearching for 15 in the tree");
        System.out.println(tree.search(15));

        System.out.println("\nSearching for 22 in the tree");
        System.out.println(tree.search(22));

        System.out.println("\nPreorder traversal of binary tree is");
        ArrayList<BSTNode> sol = tree.getPreorder();
        printNodes(sol);

        System.out.println("\nInorder traversal of binary tree is");
        sol = tree.getInorder();
        printNodes(sol);

        System.out.println("\nPostorder traversal of binary tree is");
        sol = tree.getPostorder();
        printNodes(sol);

        tree.insert(8);
        System.out.println("\nInorder traversal of binary tree is");
        sol = tree.getInorder();
        printNodes(sol);

        System.out.println("\nVerifying binary search tree");
        System.out.println(tree.isValidBST());
    }
}
