package avl;

import java.util.LinkedList;

public class AVLTree<T extends Comparable<T>> {

    private TreeNode<T> root;
    public int size;

    public AVLTree() {
        this.root = null;
        this.size = 0;
    }

    ////////////////////////////////////////////////////////
    // FIRST AFTER (NEW METHOD)

    public T firstAfter(T v) {
        TreeNode<T> current = root;
        T answer = null;

        while (current != null) {
            int cmp = current.value.compareTo(v);

            if (cmp < 0) {
                // current.value < v → too small → go right
                current = current.right;
            } else {
                // current.value >= v → possible answer
                answer = current.value;
                current = current.left; // try to find smaller valid one
            }
        }

        return answer; // null if none exists
    }

    ////////////////////////////////////////////////////////

    public boolean exists(T value) {
        return existsHelper(value, root);
    }

    private boolean existsHelper(T value, TreeNode<T> root) {
        if (root == null) return false;

        int cmp = value.compareTo(root.value);

        if (cmp == 0) return true;
        if (cmp < 0) return existsHelper(value, root.left);
        else return existsHelper(value, root.right);
    }

    ////////////////////////////////////////////////////////

    public T min() {
        if (root == null) return null;
        return minValueInSubtree(root);
    }

    private T minValueInSubtree(TreeNode<T> root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.value;
    }

    public T max() {
        if (root == null) return null;
        return maxValueInSubtree(root);
    }

    private T maxValueInSubtree(TreeNode<T> root) {
        while (root.right != null) {
            root = root.right;
        }
        return root.value;
    }

    ////////////////////////////////////////////////////////

    public int insert(T value) {
        if (!exists(value)) {
            root = insertHelper(value, root);
            size++;
        }
        return size;
    }

    private TreeNode<T> insertHelper(T value, TreeNode<T> root) {

        if (root == null) {
            return new TreeNode<>(value);
        }

        int cmp = value.compareTo(root.value);

        if (cmp < 0) {
            root.left = insertHelper(value, root.left);
        } else if (cmp > 0) {
            root.right = insertHelper(value, root.right);
        } else {
            return root;
        }

        updateHeight(root);
        return rebalance(root);
    }

    ////////////////////////////////////////////////////////

    public void remove(T value) {
        if (exists(value)) {
            root = removeHelper(value, root);
            size--;
        }
    }

    private TreeNode<T> removeHelper(T value, TreeNode<T> root) {

        if (root == null) return null;

        int cmp = value.compareTo(root.value);

        if (cmp < 0) {
            root.left = removeHelper(value, root.left);
        } else if (cmp > 0) {
            root.right = removeHelper(value, root.right);
        } else {

            if (root.left == null || root.right == null) {
                root = (root.left != null) ? root.left : root.right;
            } else {
                T successor = minValueInSubtree(root.right);
                root.value = successor;
                root.right = removeHelper(successor, root.right);
            }
        }

        if (root == null) return null;

        updateHeight(root);
        return rebalance(root);
    }

    ////////////////////////////////////////////////////////
    // BALANCE METHODS

    private void updateHeight(TreeNode<T> root) {
        int leftHeight = (root.left == null) ? -1 : root.left.height;
        int rightHeight = (root.right == null) ? -1 : root.right.height;
        root.height = 1 + Math.max(leftHeight, rightHeight);
    }

    private int getBalance(TreeNode<T> root) {
        if (root == null) return 0;

        int leftHeight = (root.left == null) ? -1 : root.left.height;
        int rightHeight = (root.right == null) ? -1 : root.right.height;

        return leftHeight - rightHeight;
    }

    private TreeNode<T> rebalance(TreeNode<T> root) {

        int balance = getBalance(root);

        if (balance > 1) {
            if (getBalance(root.left) < 0) {
                root.left = leftRotate(root.left);
            }
            return rightRotate(root);
        }

        if (balance < -1) {
            if (getBalance(root.right) > 0) {
                root.right = rightRotate(root.right);
            }
            return leftRotate(root);
        }

        return root;
    }

    ////////////////////////////////////////////////////////
    // ROTATIONS

    private TreeNode<T> rightRotate(TreeNode<T> root) {

        TreeNode<T> newRoot = root.left;
        TreeNode<T> temp = newRoot.right;

        newRoot.right = root;
        root.left = temp;

        updateHeight(root);
        updateHeight(newRoot);

        return newRoot;
    }

    private TreeNode<T> leftRotate(TreeNode<T> root) {

        TreeNode<T> newRoot = root.right;
        TreeNode<T> temp = newRoot.left;

        newRoot.left = root;
        root.right = temp;

        updateHeight(root);
        updateHeight(newRoot);

        return newRoot;
    }

    ////////////////////////////////////////////////////////

    public TreeNode<T> getRoot() {
        return this.root;
    }

    public LinkedList<T> enumerate() {
        return enumerateHelper(this.root);
    }

    private LinkedList<T> enumerateHelper(TreeNode<T> root) {
        if (root == null) {
            return new LinkedList<T>();
        } else {
            LinkedList<T> list = enumerateHelper(root.left);
            list.addLast(root.value);
            list.addAll(enumerateHelper(root.right));
            return list;
        }
    }
}