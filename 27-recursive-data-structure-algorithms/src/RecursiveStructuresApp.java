/** Demonstrates recursive traversal on an array and a custom linked list. */
public final class RecursiveStructuresApp {
    private RecursiveStructuresApp() {
    }

    public static void main(String[] args) {
        int[] readings = {12, 18, 18, 24, 31};
        System.out.println("Array sum: " + RecursiveArrayAlgorithms.sum(readings));
        System.out.println("Array maximum: " + RecursiveArrayAlgorithms.maximum(readings));
        System.out.println("First index of 18: " + RecursiveArrayAlgorithms.firstIndexOf(readings, 18));
        System.out.println("Sorted ascending: " + RecursiveArrayAlgorithms.isSortedAscending(readings));

        RecursiveLinkedList<String> checkpoints = new RecursiveLinkedList<>();
        checkpoints.addLast("plan");
        checkpoints.addLast("build");
        checkpoints.addLast("verify");
        System.out.println("\nCheckpoints: " + checkpoints);
        System.out.println("Count: " + checkpoints.size());
        System.out.println("Contains build: " + checkpoints.contains("build"));
        System.out.println("Index of verify: " + checkpoints.indexOf("verify"));
        checkpoints.reverse();
        System.out.println("Reversed: " + checkpoints);
    }
}
