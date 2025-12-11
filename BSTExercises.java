public class BSTExercises {

    // Task 11 – Build BST from Array
    public static BST<Integer> fromArray(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException();
        }

        BST<Integer> tree = new BST<>();

        for (int value : values) {
            tree.insert(value);
        }

        return tree;
    }
}
