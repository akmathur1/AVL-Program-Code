package avl;

import java.util.LinkedList;

public class AVLTree<T extends Comparable<T>> {

	/*
	 * For the AVL Lab, find all 'FIXME's and supply the code asked for.
	 */

	private TreeNode<T> root;
	public int size;

	public AVLTree() {
		this.root = null;
		this.size = 0;
	}

	////////////////////////////////////////////////////////

	//
	// exists()
	// Check whether a specified value exists in the set
	//
	public boolean exists(T value) {
		return false;
	}

	//
	// existsHelper()
	// (Optionally) recursive procedure to traverse a tree
	// rooted at "root" to find a specified value.
	//
	// RETURNS: true if the value is found, else false
	//
	private boolean existsHelper(T value, TreeNode<T> root) {
		return false;
	}

	////////////////////////////////////////////////////////

	//
	// min()
	// Return the minimum value in the set
	//
	// If the set is empty, result is undefined.
	//
	public T min() {
		return null;
	}

	//
	// minValueInSubTree()
	// Find the smallest value in the subtree rooted at
	// the specified node.
	//
	// ASSUMED: root is not null.
	//
	private T minValueInSubtree(TreeNode<T> root) {
		return null;
	}

	//
	// max()
	// Return the maximum value in the set
	//
	// If the set is empty, result is undefined.
	//

	public T max() {
		return null;
	}

	//
	// maxValueInSubTree()
	// Find the largest value in the subtree rooted at
	// the specified node.
	//
	// ASSUMED: root is not null.
	//
	private T maxValueInSubtree(TreeNode<T> root) {
		return null;	
	}

	////////////////////////////////////////////////////////

	//
	// insert()
	// Insert the specified value in the set if it does not
	// already exist.
	//
	// RETURNS: the size of the set after insertion.
	//
	public int insert(T value) {
		return -1;
	}

	//
	// insertHelper()
	// Recursive procedure to insert a value into the subtree
	// rooted at "root". If value is already present in the
	// tree, nothing is inserted.
	//
	// RETURNS: root node of subtree after insertion
	//
	// FIXME: add the necessary code to this function
	// to maintain height and rebalance the tree when
	// a node is inserted.
	//
	private TreeNode<T> insertHelper(T value, TreeNode<T> root) {
		return null;
	}

	////////////////////////////////////////////////////////

	//
	// remove()
	// Remove a value from the set if it is present
	//
	public void remove(T value) {
		return;
	}

	//
	// removeHelper()
	// Recursive procedure to remove a value from the
	// subtree rooted at "root", if it exists.
	//
	// RETURNS root node of subtree after insertion
	//
	// FIXME: add the necessary code to this function
	// to maintain height and rebalance the tree when
	// a node is removed.
	//
	private TreeNode<T> removeHelper(T value, TreeNode<T> root) {
		return null;
	}

	////////////////////////////////////////////////////////
	//
	// INTERNAL METHODS FOR MAINTAINING BALANCE
	//

	// updateHeight()
	//
	// Recompute the height of the subtree rooted at "root",
	// assuming that its left and right children (if any)
	// have correct heights for their respective subtrees.
	//
	// EFFECT: Set the root's height field to the updated value
	//
	private void updateHeight(TreeNode<T> root) {
		// FIXME: fill in the update code
	}

	//
	// getBalance()
	// Return the balance factor of a subtree rooted at "root"
	// (left subtree height - right subtree height)
	//
	private int getBalance(TreeNode<T> root) {
		// FIXME: fill in the balance computation
		return 0;
	}

	//
	// rebalance()
	//
	// Rebalance an AVL subtree, rooted at "root", that has possibly
	// been unbalanced by a single node's insertion or deletion.
	//
	// RETURNS: the root of the subtree after rebalancing
	//
	private TreeNode<T> rebalance(TreeNode<T> root) {
		// FIXME: fill in the rebalancing code
		return null;
	}

	//
	// rightRotate() (Clockwise)
	// Perform a right rotation on a tree rooted at "root"
	// The tree's root is assumed to have a left child.
	//
	// Tree Before: Tree After:
	// c (root) b
	// / \ / \
	// b t4 a c
	// / \ / \ / \
	// a t3 t1 t2 t3 t4
	// / \
	// t1 t2
	//
	// RETURNS: the new root after rotation.
	//
	private TreeNode<T> rightRotate(TreeNode<T> root) {
		// FIXME: fill in the rotation code
		return null;
	}

	//
	// leftRotate()
	// Perform a left rotation on a tree rooted at "root"
	// The tree's root is assumed to have a right child.
	//
	// Tree Before: Tree After:
	// (root)
	// / \ / \
	// ? ? ? ?
	// ... ... / \ / \
	// ? ? ? ?
	//
	//
	//
	// RETURNS: the new root after rotation.
	//
	private TreeNode<T> leftRotate(TreeNode<T> root) {
		// FIXME: fill in the rotation code
		return null;
	}

	/////////////////////////////////////////////////////////////
	//
	// METHODS USED TO VALIDATE CORRECTNESS OF TREE
	// (You should not have to touch these)
	//

	//
	// getRoot()
	// Return the root node of the tree (for validation only!)
	//
	public TreeNode<T> getRoot() {
		return this.root;
	}

	//
	// enumerate()
	// Return the contents of the tree as an ordered list
	//
	public LinkedList<T> enumerate() {
		return enumerateHelper(this.root);
	}

	//
	// enumerateHelper()
	// Enumerate the contents of the tree rooted at "root" in order
	// as a linked list
	//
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
