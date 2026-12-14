
import java.util.Arrays;
import java.util.NoSuchElementException;

public class BasicDataStructures {

    // Dynamic Array
    static class DynamicArray {
        private int[] data = new int[4];
        private int size = 0;

        public void add(int value) {
            if (size == data.length) {
                data = Arrays.copyOf(data, data.length * 2);
            }
            data[size++] = value;
        }

        public int get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException();
            }
            return data[index];
        }

        public void print() {
            System.out.println(
                    Arrays.toString(Arrays.copyOf(data, size)));
        }
    }

    // Singly Linked List
    static class LinkedList {

        private static class Node {
            int value;
            Node next;

            Node(int value) {
                this.value = value;
            }
        }

        private Node head;
        private Node tail;

        public void addFirst(int value) {
            Node node = new Node(value);
            node.next = head;
            head = node;

            if (tail == null) {
                tail = node;
            }
        }

        public void addLast(int value) {
            Node node = new Node(value);

            if (head == null) {
                head = tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }

        public int removeFirst() {
            if (head == null) {
                throw new NoSuchElementException();
            }

            int value = head.value;
            head = head.next;

            if (head == null) {
                tail = null;
            }

            return value;
        }

        public void print() {
            Node current = head;

            while (current != null) {
                System.out.print(current.value + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }

    // Stack: LIFO
    static class Stack {
        private final LinkedList list = new LinkedList();

        public void push(int value) {
            list.addFirst(value);
        }

        public int pop() {
            return list.removeFirst();
        }
    }

    // Queue: FIFO
    static class Queue {
        private final LinkedList list = new LinkedList();

        public void enqueue(int value) {
            list.addLast(value);
        }

        public int dequeue() {
            return list.removeFirst();
        }
    }

    public static void demo() {
        System.out.println("\n--- Basic Data Structures ---");

        DynamicArray array = new DynamicArray();
        array.add(10);
        array.add(20);
        array.add(30);

        System.out.print("Array: ");
        array.print();
        System.out.println("Element at index 1: " + array.get(1));

        LinkedList list = new LinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        System.out.print("Linked List: ");
        list.print();

        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack pop: " + stack.pop());

        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Queue dequeue: " + queue.dequeue());
    }
}

