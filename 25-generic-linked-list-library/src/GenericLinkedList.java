import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A compact, generic singly linked list with the core operations exposed by a
 * collection-style API. The list stores no sentinel node, so the head and tail
 * references always point at real values when the list is nonempty.
 */
public final class GenericLinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void addFirst(T value) {
        Node<T> newHead = new Node<T>(value, head);
        head = newHead;
        if (tail == null) {
            tail = newHead;
        }
        size++;
    }

    public void addLast(T value) {
        Node<T> newTail = new Node<T>(value, null);
        if (tail == null) {
            head = newTail;
        } else {
            tail.next = newTail;
        }
        tail = newTail;
        size++;
    }

    public void insert(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Insertion index: " + index);
        }
        if (index == 0) {
            addFirst(value);
            return;
        }
        if (index == size) {
            addLast(value);
            return;
        }

        Node<T> previous = nodeAt(index - 1);
        previous.next = new Node<T>(value, previous.next);
        size++;
    }

    public T get(int index) {
        return nodeAt(index).value;
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Removal index: " + index);
        }
        if (index == 0) {
            T removed = head.value;
            head = head.next;
            size--;
            if (size == 0) {
                tail = null;
            }
            return removed;
        }

        Node<T> previous = nodeAt(index - 1);
        Node<T> removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) {
            tail = previous;
        }
        size--;
        return removed.value;
    }

    public boolean removeValue(T value) {
        int index = indexOf(value);
        if (index == -1) {
            return false;
        }
        remove(index);
        return true;
    }

    public boolean contains(T value) {
        return indexOf(value) != -1;
    }

    public int indexOf(T value) {
        int index = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            if (Objects.equals(current.value, value)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> next = head;

            @Override
            public boolean hasNext() {
                return next != null;
            }

            @Override
            public T next() {
                if (next == null) {
                    throw new NoSuchElementException("No more list values");
                }
                T value = next.value;
                next = next.next;
                return value;
            }
        };
    }

    private Node<T> nodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Access index: " + index);
        }
        Node<T> current = head;
        for (int position = 0; position < index; position++) {
            current = current.next;
        }
        return current;
    }

    private static final class Node<E> {
        private final E value;
        private Node<E> next;

        private Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }
}
