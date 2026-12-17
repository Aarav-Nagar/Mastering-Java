import java.util.StringJoiner;

/**
 * A compact singly linked list whose core queries are expressed recursively.
 */
public final class RecursiveLinkedList<T> {
    private Node<T> head;

    public void addLast(T value) {
        Node<T> newNode = new Node<>(value);
        if (head == null) {
            head = newNode;
        } else {
            addLast(head, newNode);
        }
    }

    public int size() {
        return size(head);
    }

    public boolean contains(T target) {
        return contains(head, target);
    }

    public int indexOf(T target) {
        return indexOf(head, target, 0);
    }

    public void reverse() {
        head = reverse(head, null);
    }

    @Override
    public String toString() {
        StringJoiner items = new StringJoiner(", ", "[", "]");
        appendTo(items, head);
        return items.toString();
    }

    private void addLast(Node<T> current, Node<T> newNode) {
        if (current.next == null) {
            current.next = newNode;
            return;
        }
        addLast(current.next, newNode);
    }

    private int size(Node<T> current) {
        return current == null ? 0 : 1 + size(current.next);
    }

    private boolean contains(Node<T> current, T target) {
        if (current == null) {
            return false;
        }
        if (java.util.Objects.equals(current.value, target)) {
            return true;
        }
        return contains(current.next, target);
    }

    private int indexOf(Node<T> current, T target, int index) {
        if (current == null) {
            return -1;
        }
        if (java.util.Objects.equals(current.value, target)) {
            return index;
        }
        return indexOf(current.next, target, index + 1);
    }

    private Node<T> reverse(Node<T> current, Node<T> previous) {
        if (current == null) {
            return previous;
        }
        Node<T> next = current.next;
        current.next = previous;
        return reverse(next, current);
    }

    private void appendTo(StringJoiner items, Node<T> current) {
        if (current == null) {
            return;
        }
        items.add(String.valueOf(current.value));
        appendTo(items, current.next);
    }

    private static final class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value) {
            this.value = value;
        }
    }
}
