import java.util.List;

public class MyQueue<T> {
    private DoublyLinkedList<T> list = new DoublyLinkedList<>();

    public void enqueue(T item) {
        list.addLast(item);
    }

    public T dequeue() {
        return list.removeFirst();
    }

    public boolean remove(T item) {
        return list.removeFirstOccurrence(item);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    public List<T> asList() {
        return list.toList();
    }
}
