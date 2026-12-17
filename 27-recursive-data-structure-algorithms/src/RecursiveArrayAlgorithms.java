/**
 * Recursive algorithms for integer arrays. Each public method checks its
 * boundary once, then delegates traversal to an index-based helper.
 */
public final class RecursiveArrayAlgorithms {
    private RecursiveArrayAlgorithms() {
        // Utility class.
    }

    public static int sum(int[] values) {
        requireValues(values);
        return sum(values, 0);
    }

    public static int maximum(int[] values) {
        requireValues(values);
        if (values.length == 0) {
            throw new IllegalArgumentException("maximum requires at least one value.");
        }
        return maximum(values, 0);
    }

    public static int firstIndexOf(int[] values, int target) {
        requireValues(values);
        return firstIndexOf(values, target, 0);
    }

    public static boolean isSortedAscending(int[] values) {
        requireValues(values);
        return isSortedAscending(values, 0);
    }

    private static int sum(int[] values, int index) {
        if (index == values.length) {
            return 0;
        }
        return values[index] + sum(values, index + 1);
    }

    private static int maximum(int[] values, int index) {
        if (index == values.length - 1) {
            return values[index];
        }
        return Math.max(values[index], maximum(values, index + 1));
    }

    private static int firstIndexOf(int[] values, int target, int index) {
        if (index == values.length) {
            return -1;
        }
        if (values[index] == target) {
            return index;
        }
        return firstIndexOf(values, target, index + 1);
    }

    private static boolean isSortedAscending(int[] values, int index) {
        if (index >= values.length - 1) {
            return true;
        }
        return values[index] <= values[index + 1]
                && isSortedAscending(values, index + 1);
    }

    private static void requireValues(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values cannot be null.");
        }
    }
}
