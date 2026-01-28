package org.example;

import java.time.temporal.ValueRange;
import java.util.ArrayList;

public class BST {
     static class Node {
         int data;
         Node left;
         Node right;

         Node(int data) {
             this.data = data;
         }

         public static Node insert(Node root, int data) {
             if(root == null) {
                 root = new Node(data);
                 return root;
             }

             if(data > root.data) {
                 root.right = insert(root.right,data);
             } else {
                 root.left = insert(root.left,data);
             }

             return root;
         }

         public static void print(Node root) {
             if(root == null) {
                 System.out.print(" ");
                 return;
             }
             print(root.left);
             System.out.print(root.data + " ");
             print(root.right);

         }
     }

     static boolean search(Node root, int key) {
         if(root == null) {
             return false;
         }

         if(root.data > key) {
             return search(root.left,key);
         }

         if(root.data == key) {
             return true;
         }

         return search(root.right,key);
     }

     static Node Delete(Node root,int value) {
         // search for the value
         if(root.data > value) {
             root.left = Delete(root.left,value);
         }
         else if(root.data < value) {
             root.right = Delete(root.right,value);
         }
            //if not greater or lesser, then it must be equal so this is the case for that
         else {
             // case1 - Node with no child
             if(root.left == null && root.right == null) {
                 return null;
             }

             //case 2 : has one child
             if(root.left ==null ) {
                 return root.right;
             }
             else if (root.right == null) {
                 return root.left;
             }

             //case 3 - Node have two children - find inorder succcessor - left most child of right subtree
             Node IS = InorderSuccessor(root.right);
             root.data  = IS.data;
             root.right = Delete(root.right,IS.data);
         }
         return root;

     }

    public static Node InorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }


    public static void printPaths(Node root, ArrayList<Integer> path) {

         if(root == null) {
             return;
         }

         path.add(root.data);
         if(root.left == null && root.right == null) {

             // leaf node
             printpath(path);

         } else {

             //non leaf travel further
             printPaths(root.left, path);
             printPaths(root.right, path);
         }

         //remove last value to go to the different path
         path.remove(path.size()-1);
    }

    public static void printpath(ArrayList<Integer> path) {
         for(int i : path) {
             System.out.print(i +"->");
         }
         System.out.println();
    }


    /*
    Problem: Print number of values in the BST which falls under given range
     */
    public static void printInRange(Node root, int min, int max) {
        if(root == null) {
            System.out.print(" ");
            return;
        }

        if(root.data >= min && root.data <= max) {
            printInRange(root.left,min,max);
            System.out.print(root.data + " ");
            printInRange(root.right,min,max);
        }

        if( min > root.data) {
            printInRange(root.right,min,max);
        }
        if(max < root.data) {
            printInRange(root.left,min,max);
        }
    }

     public static void main(String args[]) {
         int[] value = { 8,5,3,1,4,6,10,11,14};
         Node root = null;
         for(int i : value) {
             root = Node.insert(root,i);
         }

         //PrintAllPaths
         printPaths(root,new ArrayList<>());

         Node.print(root);
         boolean flag = search(root,21);
         System.out.println(flag);

         //Delete
         System.out.println("####Delete##########");
         Node.print(root);
         System.out.println(" ");
         Delete(root,5);
         Node.print(root);
         System.out.println("\n####Delete##########");


         // PrintInrange
         System.out.println("Before print");
//         Node.print(root);
         printInRange(root,6,10);




     }
}
