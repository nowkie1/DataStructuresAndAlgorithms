
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class MinHeap {

    private final ArrayList<Integer> heap = new ArrayList<>();

    public void insert(int value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap.get(index) >= heap.get(parent)) {
                break;
            }

            swap(index, parent);
            index = parent;
        }
    }

    public int peek() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException();
        }

        return heap.get(0);
    }

    public int extractMin() {
        int min = peek();
        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return min;
    }

    private void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < heap.size()
                    && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }

            if (right < heap.size()
                    && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public static void demo() {
        MinHeap minHeap = new MinHeap();

        int[] values = {40, 20, 30, 10, 50};

        for (int value : values) {
            minHeap.insert(value);
        }

        System.out.println("\n--- Min Heap ---");
        System.out.println("Heap: " + minHeap.heap);
        System.out.println("Minimum: " + minHeap.peek());
        System.out.println("Extracted: " + minHeap.extractMin());
        System.out.println("Updated heap: " + minHeap.heap);
    }
}

