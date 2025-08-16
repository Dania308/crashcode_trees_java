
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeExample {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    Node root;

    public BinaryTreeExample() {
        root = null;
    }

    void inOrder(Node node) {
        if (node != null) {
            inOrder(node.left);
            System.out.println(node.data + " ");
            inOrder(node.right);
        }
    }

    void preOrder(Node node) {
        if (node != null) {
            System.out.println(node.data + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.println(node.data + " ");
        }
    }

    void levelOrder() {
        if (root == null) {
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            System.out.println(current.data + " ");
            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }
    }

    void insert(int value) {
        Node newNode = new Node(value);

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
            } else {
                queue.add(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.add(current.right);
            }
        }
    }

    boolean search(int value) {
        if (root == null) {
            return false;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.data == value) {
                return true;
            }

            if (current.left != null) {
                queue.add(current.left);
            }

            if (current.right != null) {
                queue.add(current.right);
            }
        }

        return false;
    }

    void delete(int value) {
        if (root == null) {
            return;
        }

        if (root.left == null && root.right == null) {
            if (root.data == value)
                root = null;
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        Node nodeToDelete = null;
        Node lastNode = null;
        Node parentOfLast = null;

        while (!queue.isEmpty()) {
            lastNode = queue.poll();

            if (lastNode.data == value) {
                nodeToDelete = lastNode;
            }

            if (lastNode.left != null) {
                parentOfLast = lastNode;
                queue.add(lastNode.left);
            }

            if (lastNode.right != null) {
                parentOfLast = lastNode;
                queue.add(lastNode.right);
            }
        }

        if (nodeToDelete != null) {
            nodeToDelete.data = lastNode.data; // inlocuim cu ultimul nod
            if (parentOfLast.right == lastNode)
                parentOfLast.right = null;
            else
                parentOfLast.left = null;
        }
    }
}