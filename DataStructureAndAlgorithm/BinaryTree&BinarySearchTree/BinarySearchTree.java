import java.util.Scanner;
import java.io.*;

//Binary Search Tree Class.
public class BinarySearchTree {
    Node root;

    class Node {
        private int data;
        Node left;
        Node right;

        // Node class represents each element in the tree
        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    // insert a new Node.
    void insert(int data) {
        root = insertRec(root, value);
    }

    Node insertRec(Node root,int value){
          if(root == null){
            root = new Node(value);
            return root;
          }
          if(value < root.data);
             root.left = insertRec(root.left, value);
          else
            root.right = insertRec(root.right, value);
            return root;
    }

    // Print all leaf nodes of a Binary Search Tree.
    void printLeafNodes(Node node) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            System.out.println(node.data + " ");
            return;
        }
        if (node.left != null) {
            printLeafNodes(node.left);
        }
        if (node.right != null) {
            printLeafNodes(node.right);
        }
        // search a number and display it's position.
    }
    }

    void inOrderTraversal(Node root) {
        if (root == null) {
            return;
        }
        inOrderTraversal(root.left);
        System.out.println(root.data + " ");
        inOrderTraversal(root.right);
    }

    public static void main(String[] args) {
        System.out.println("\n \t \t \t \t \t \t \t \t Program to Perform Operations in BinarySearchTree");
        System.out.println("\n \t \t \t \t \t \t \t \t====================================================");
        Scanner read = new Scanner(System.in);
        System.out.println("\n \t \t \t \t \t \t \t \t User:Enter your name");
        String userName = read.nextLine();
        int[] values = { 5, 1, 3, 4, 2, 7 };
        Node root = null;
        int choice;
        while (true) {
            if (choice == 5) {
                break;
            }
            System.out.println("\n \t \t \t \t \t \t \t Actions:...");
            System.out.println(
                    "\n \t \t \t \t \t \t \t 1.Print the Nodes according to the InOrder Traversal of BinarySearchTree");
            System.out.println("\n \t \t \t \t \t \t \t 2.Enter a number and Print the Parent and Child nodes of it");
            System.out.println(
                    "\n \t \t \t \t \t \t \t 3.Find the particular key in the Binary Search Tree and if it exists return address");
            System.out.println("\n \t \t \t \t \t \t \t 4.Print the Leaf nodes of the given Binary Tree");
            System.out.println("\n \t \t \t \t \t \t \t 5.Exit");
            System.out.println("\n \t \t \t \t \t \t \t \t Which actions " + userName
                    + "! Would you Like to perform from the given above?:...");
            choice = read.nextInt();

            switch (choice) {
                case 1:
                    inOrderTraversal(root);
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                default:
                    System.out.println("\n Invalid Input,Please try again");
                    continue;
                    break;
            }
        }

    }
}