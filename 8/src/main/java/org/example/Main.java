package org.example;

public class Main {
    static class Node{
        int value;
        Node left, right;
        Node(int value){ this.value = value; }

    }
    public static int countNodes(Node n){
        if (n == null)return 0;
        return 1 + countNodes(n.left) + countNodes(n.right);

    }
    public static int countLeaves(Node n) {
        if (n == null) {
            return 0;

        }
        if (n.left == null && n.right == null) {
            return 1;

        }
        return countLeaves(n.left) + countLeaves(n.right);

    }
    public static int minValue(Node n) {
        if (n == null) {
            throw new IllegalArgumentException("Árvore vazia");

        }
        while (n.left != null) {
            n = n.left;

        }

        return n.value;

    }
    public static int maxValue(Node n) {
        if (n == null) {
            throw new IllegalArgumentException("Árvore vazia");

        }
        while (n.right != null) {
            n = n.right;

        }

        return n.value;

    }
    public static int height(Node n) {
        if (n == null) {
            return -1;

        }

        int leftHeight = height(n.left);
        int rightHeight = height(n.right);

        return 1 + Math.max(leftHeight, rightHeight);

    }
    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(3);
        root.right = new Node(10);
        root.left.right = new Node(6);
        root.left.left = new Node(1);
        root.right.right = new Node(14);

        System.out.println("Total de nós: " + countNodes(root));
        System.out.println("Total de folhas: " + countLeaves(root));
        System.out.println("Min: " + minValue(root));
        System.out.println("Max: " + maxValue(root));
        System.out.println("Altura: " + height(root));

    }
}