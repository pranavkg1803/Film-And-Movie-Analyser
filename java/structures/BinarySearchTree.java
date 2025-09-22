import java.util.Comparator;

public class BinarySearchTree<E> {
    private Node<E> root;
    private Comparator<E> comparator;

    public BinarySearchTree(Comparator<E> comparator) {
        this.comparator = comparator;
        this.root = null;
    }

    public void insert(E element) {
        Node<E> newNode = new Node<>(element);
        if (root == null) {
            root = newNode;
            return;
        }

        Node<E> current = root;
        Node<E> parent = null;

        while (current != null) {
            parent = current;
            if (comparator.compare(newNode.element, current.element) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (comparator.compare(newNode.element, parent.element) < 0) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
    }

    public boolean contains(E element) {
        Node<E> current = root;

        while (current != null) {
            if (comparator.compare(element, current.element) == 0) {
                return true;
            } else if (comparator.compare(element, current.element) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    public void remove(E element) {
        root = remove(root, element);
    }

    private Node<E> remove(Node<E> node, E element) {
        if (node == null) {
            return null;
        }

        int cmp = comparator.compare(element, node.element);

        if (cmp < 0) {
            node.left = remove(node.left, element);
        } else if (cmp > 0) {
            node.right = remove(node.right, element);
        } else {
            if (node.left == null && node.right == null) {
                node = null;
            } else if (node.left == null) {
                node = node.right;
            } else if (node.right == null) {
                node = node.left;
            } else {
                Node<E> successor = findSuccessor(node.right);
                node.element = successor.element;
                node.right = remove(node.right, successor.element);
            }
        }

        return node;
    }

    private Node<E> findSuccessor(Node<E> node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    private static class Node<E> {
        private E element;
        private Node<E> left;
        private Node<E> right;

        public Node(E element) {
            this.element = element;
            this.left = null;
            this.right = null;
        }
    }
}
