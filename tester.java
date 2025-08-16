public class tester {
    public static void main(String[] args) {

        // first tree - creez nod manual
        BinaryTreeExample tree = new BinaryTreeExample();
        tree.root = new BinaryTreeExample.Node(10);

        tree.root.left = new BinaryTreeExample.Node(5);
        tree.root.right = new BinaryTreeExample.Node(20);
        tree.root.left.left = new BinaryTreeExample.Node(3);
        tree.root.left.right = new BinaryTreeExample.Node(7);
        tree.root.right.right = new BinaryTreeExample.Node(15);
        tree.root.right.left = new BinaryTreeExample.Node(25);

        System.out.println("In-order: ");
        tree.inOrder(tree.root);

        System.out.println("Pre-order: ");
        tree.preOrder(tree.root);

        System.out.println("Post-order: ");
        tree.postOrder(tree.root);

        System.out.println("Este numarul 7 in tree: " + tree.search(7));

        // second tree - cu metoda insert din BinaryTreeExample class
        BinaryTreeExample secondTree = new BinaryTreeExample();
        secondTree.insert(11);
        secondTree.insert(22);
        secondTree.insert(76);
        secondTree.insert(77);
        secondTree.insert(45);
        secondTree.insert(62);

        System.out.println("In order: ");
        secondTree.inOrder(secondTree.root);

        System.out.println("Pre-order: ");
        secondTree.preOrder(secondTree.root);

        System.out.println("Post-order: ");
        secondTree.postOrder(secondTree.root);

        System.out.println("Este numarul 11 in tree: " + secondTree.search(11));

        secondTree.delete(45);
        secondTree.inOrder(secondTree.root);

        // Binary Search Tree BST

        BinarySearchTree searchTree = new BinarySearchTree();
        searchTree.insert(11);

    }
}
