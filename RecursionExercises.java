package recursionexample;

public class RecursionExercises {

    // Task 1 – Recursive Factorial
    public static long factorialRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    // Task 2 – Iterative Factorial
    public static long factorialIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Task 3 – Recursive Fibonacci
    public static long fibonacciRecursive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException();
        }
        if (n == 0) return 0;
        if (n == 1) return 1;

        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    // Task 4 – Recursive Sum of an Array (with Helper)
    public static long sumArray(int[] data) {
        if (data == null) {
            throw new IllegalArgumentException();
        }
        return sumArrayFromIndex(data, 0);
    }

    private static long sumArrayFromIndex(int[] data, int index) {
        if (index == data.length) {
            return 0;
        }
        return data[index] + sumArrayFromIndex(data, index + 1);
    }

    // Task 5 – Recursive String Reverse
    public static String reverse(String s) {
        if (s == null) return null;
        if (s.length() <= 1) return s;

        return reverse(s.substring(1)) + s.charAt(0);
    }
}
