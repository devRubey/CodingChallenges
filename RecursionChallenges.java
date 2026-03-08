import java.util.*;

/**
 * Recursion Challenges
 * A collection of classic recursive problems with clean implementations.
 */
public class RecursionChallenges {

    /**
     * Fibonacci Sequence (with memoization)
     * Time: O(n) | Space: O(n)
     * Returns the nth Fibonacci number.
     */
    public static long fibonacci(int n, Map<Integer, Long> memo) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        long result = fibonacci(n - 1, memo) + fibonacci(n - 2, memo);
        memo.put(n, result);
        return result;
    }

    // Convenience wrapper
    public static long fibonacci(int n) {
        return fibonacci(n, new HashMap<>());
    }


    /**
     * Factorial
     * Time: O(n) | Space: O(n)
     * Returns n! (n factorial).
     */
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Factorial not defined for negative numbers");
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }


    /**
     * Flatten Nested List
     * Time: O(n) | Space: O(n)
     * Recursively flattens a nested List<Object> of any depth.
     */
    public static List<Integer> flattenList(List<Object> list) {
        List<Integer> result = new ArrayList<>();
        for (Object item : list) {
            if (item instanceof List) {
                result.addAll(flattenList((List<Object>) item));
            } else {
                result.add((Integer) item);
            }
        }
        return result;
    }


    /**
     * Power Function (fast exponentiation)
     * Time: O(log n) | Space: O(log n)
     * Calculates base^exp recursively.
     */
    public static double power(double base, int exp) {
        if (exp == 0) return 1;
        if (exp % 2 == 0) {
            double half = power(base, exp / 2);
            return half * half;
        }
        return base * power(base, exp - 1);
    }


    public static void main(String[] args) {
        // Fibonacci
        System.out.println("Fibonacci:");
        System.out.println(fibonacci(0));  // 0
        System.out.println(fibonacci(1));  // 1
        System.out.println(fibonacci(10)); // 55
        System.out.println(fibonacci(20)); // 6765

        // Factorial
        System.out.println("\nFactorial:");
        System.out.println(factorial(0));  // 1
        System.out.println(factorial(5));  // 120
        System.out.println(factorial(10)); // 3628800

        // Flatten List
        System.out.println("\nFlatten List:");
        List<Object> nested = new ArrayList<>();
        nested.add(1);
        List<Object> inner = new ArrayList<>();
        inner.add(2);
        List<Object> deep = new ArrayList<>();
        deep.add(3);
        inner.add(deep);
        nested.add(inner);
        nested.add(4);
        System.out.println(flattenList(nested)); // [1, 2, 3, 4]

        // Power
        System.out.println("\nPower:");
        System.out.println(power(2, 10)); // 1024.0
        System.out.println(power(3, 4));  // 81.0
        System.out.println(power(5, 0));  // 1.0
    }
}
