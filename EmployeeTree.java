package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Binary tree of employees. Nodes are inserted in level order (breadth-first):
 * fill the left child first, then the right, then move on to the next node in the level order.
 */
public class EmployeeTree {

    private static class Node {
        final Employee employee;
        Node left;
        Node right;

        Node(Employee employee) {
            this.employee = employee;
        }
    }

    private Node root;
    private int count;

    /** Level-order insertion. */
    public void insert(Employee employee) {
        Node newNode = new Node(employee);
        count++;
        if (root == null) {
            root = newNode;
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            if (current.left == null) {
                current.left = newNode;
                return;
            }
            if (current.right == null) {
                current.right = newNode;
                return;
            }
            queue.add(current.left);
            queue.add(current.right);
        }
    }

    public int getCount() {
        return count;
    }

    /** Height counted in levels (a single root node has height 1). */
    public int getHeight() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    /** Level-order traversal. Each inner list holds the employees on one level. */
    public List<List<Employee>> levelOrder() {
        List<List<Employee>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Employee> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                level.add(node.employee);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            levels.add(level);
        }
        return levels;
    }
}
