package dsa;

import models.Course;

public class AVLTree {

    public class Node {
        public int key;
        public Course course;
        public int height;
        public Node left;
        public Node right;

        Node(int key, Course course) {
            this.key = key;
            this.course = course;
            this.height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public Node insert(Node node, int key, Course course) {
        if (node == null) {
            return new Node(key, course);
        }

        if (key < node.key) {
            node.left = insert(node.left, key, course);
        } else if (key > node.key) {
            node.right = insert(node.right, key, course);
        } else {
            node.course = course; // Update existing
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && key < node.left.key) {
            return rotateRight(node);
        }

        if (balance < -1 && key > node.right.key) {
            return rotateLeft(node);
        }

        if (balance > 1 && key > node.left.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        if (balance < -1 && key < node.right.key) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    public void add(Course course) {
        if (course != null) {
            root = insert(root, course.getCourseId(), course);
        }
    }

    private Course search(Node node, int key) {
        if (node == null) {
            return null;
        }
        if (key == node.key) {
            return node.course;
        }
        if (key < node.key) {
            return search(node.left, key);
        }
        return search(node.right, key);
    }

    public Course search(int key) {
        return search(root, key);
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.course);
            inorder(node.right);
        }
    }

    public void display() {
        inorder(root);
    }
}