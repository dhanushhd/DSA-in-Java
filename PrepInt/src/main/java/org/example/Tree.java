package org.example;

import javax.swing.tree.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

public class Tree {
    static class Node {
        Node left;
        Node right;
        int data;
        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int startIndex = -1;

        public static Node buildTree(int[] nodes) {
            startIndex++;
            if(nodes[startIndex] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[startIndex]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

    }

    public static void printTreePreorder(Node root) {
        // root->left>right
        if(root == null) {
            System.out.print(-1  + " ");
            return;
        }
        System.out.print(root.data + " ");
        printTreePreorder(root.left);
        printTreePreorder(root.right);
    }

    public static void printTreeInorder(Node root) {
        // left -> root -> right
        if(root == null) {
            System.out.print(-1  + " ");
            return;
        }
        printTreeInorder(root.left);
        System.out.print(root.data + " ");
        printTreeInorder(root.right);
    }


    public static void printTreePostOrder(Node root) {
        // left -> root -> right
        if(root == null) {
            System.out.print(-1  + " ");
            return;
        }
        printTreeInorder(root.left);
        printTreeInorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void printLevelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        if(root == null) {
            System.out.println("q is empty");
            return;
        }
        q.add(root);
        q.add(null);
        while(!q.isEmpty()) {
            Node currentNode = q.remove();

            if(currentNode == null) {
                System.out.println(" ");
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(currentNode.data + " ");
                if(currentNode.left != null) {
                    q.add(currentNode.left);
                }
                if(currentNode.right != null) {
                    q.add(currentNode.right);
                }
            }
        }
    }


    /*
    Calculate the count of the nodes
     */
    static int countNodes(Node root) {
        if(root == null) {
            return 0;
        } else {

            int leftcount = countNodes(root.left);
            int rightcount = countNodes(root.right);

            return leftcount+ rightcount + 1;
        }
    }

    static int sumNodes(Node root) {
        if(root == null) {
            return 0;
        } else {

            int leftcount = sumNodes(root.left);
            int rightcount = sumNodes(root.right);

            return leftcount + rightcount + root.data;
        }
    }

    static int Diameter(Node root) {
        if(root == null) {
            return 0;
        }
        int diam1 = Diameter(root.left);
        int diam2 = Diameter(root.right);
        int diam3 = height(root.left) + height(root.right) +1;

        return Math.max(diam3,Math.max(diam1,diam2));
    }

    static class TreeInfo {
        int height;
        int diam;

        public TreeInfo(int height, int diam) {
            this.height = height;
            this.diam = diam;
        }
    }

    static TreeInfo DiameterONcomeplexity(Node root) {
        if(root == null) {
            return new TreeInfo(0,0);
        }

        TreeInfo left = DiameterONcomeplexity(root.left);
        TreeInfo right = DiameterONcomeplexity(root.right);

        int myheight = Math.max(left.height,right.height)+1;

        int diam1 = left.diam;
        int diam2 = right.diam;
        int diam3 = left.height+ right.height+1;
        TreeInfo result = new TreeInfo(myheight,Math.max(Math.max(diam1,diam2),diam3));
        return result;



    }

    static int height(Node root) {
        if(root == null) {
            return 0;
        }
        int leftheight = height(root.left);
        int rightheight = height(root.right);

        return Math.max(leftheight, rightheight) + 1;
    }



        static int wholeSum = 0;
        public int sumNumbers(Node root) {
            findSum(root,0);
            return wholeSum;
        }

        private void findSum(Node node, int currentSum) {
            if(node == null){
                return;
            }

            if (node != null && node.left == null && node.right == null){
                currentSum =(currentSum * 10 )+ node.data;
                wholeSum += currentSum;
                return;
            }

            findSum(node.left,(currentSum * 10 )+ node.data);
            findSum(node.right,(currentSum * 10 )+ node.data);
        }













    public static void main(String[] args) {
        int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        printTreePreorder(root);
        System.out.println();
         printTreeInorder(root);
         System.out.println();
        printLevelOrder(root);
        int count  =countNodes(root);
        System.out.println(count);
        int sum = sumNodes(root);
        System.out.println(sum);
        int height = Diameter(root);
        System.out.println(height);

    }

}


