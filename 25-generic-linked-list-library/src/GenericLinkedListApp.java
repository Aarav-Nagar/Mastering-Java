/** Demonstrates the reusable list with strings and custom value objects. */
public final class GenericLinkedListApp {
    private GenericLinkedListApp() {
    }

    public static void main(String[] args) {
        GenericLinkedList<String> topics = new GenericLinkedList<String>();
        topics.addLast("Generics");
        topics.addLast("Iterators");
        topics.addFirst("Nodes");
        topics.insert(2, "Equality");

        System.out.println("Topics in learning order:");
        printItems(topics);
        System.out.println("Removed: " + topics.remove(1));
        System.out.println("Contains iterators: " + topics.contains("Iterators"));
        System.out.println("Topic count: " + topics.size());

        GenericLinkedList<ReadingGoal> goals = new GenericLinkedList<ReadingGoal>();
        goals.addLast(new ReadingGoal("Collections chapter", 35));
        goals.addLast(new ReadingGoal("Iterator exercises", 25));
        System.out.println("\nCustom-object goals:");
        printItems(goals);
    }

    private static <T> void printItems(Iterable<T> items) {
        for (T item : items) {
            System.out.println("- " + item);
        }
    }
}
