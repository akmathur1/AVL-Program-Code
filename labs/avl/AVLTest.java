package avl;

public class AVLTest {

    public static void main(String[] args) {

        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(3);
        tree.insert(7);

        System.out.println("Exists 7: " + tree.exists(7));
        System.out.println("Exists 99: " + tree.exists(99));

        System.out.println("Min: " + tree.min());
        System.out.println("Max: " + tree.max());

        System.out.println("In-order: " + tree.enumerate());

        AVLTree<Integer> tree2 = new AVLTree<>();
        tree2.insert(30);
        tree2.insert(20);
        tree2.insert(10);

        System.out.println("After rotation: " + tree2.enumerate());
    }
}
