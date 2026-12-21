
package smartcity.algorithms;

public class MinHeap {

    private int[] heap;
    private double[] priority;
    private int[] position;

    private int size;
    private int capacity;

    // Constructor
    public MinHeap(int capacity) {

        this.capacity = capacity;
        this.size = 0;

        heap = new int[capacity];
        priority = new double[capacity];
        position = new int[capacity];

        for (int i = 0; i < capacity; i++) {
            position[i] = -1;
        }
    }

    // Check whether heap is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Insert a vertex with priority
    public void insert(int vertex, double key) {

        if (size == capacity) {
            System.out.println("Heap is full!");
            return;
        }

        if (position[vertex] != -1) {
            decreaseKey(vertex, key);
            return;
        }

        int i = size;

        heap[i] = vertex;
        priority[vertex] = key;
        position[vertex] = i;

        size++;

        bubbleUp(i);
    }

    // Decrease priority of a vertex
    public void decreaseKey(int vertex, double newKey) {

        int i = position[vertex];

        if (i == -1 || newKey >= priority[vertex]) {
            return;
        }

        priority[vertex] = newKey;

        bubbleUp(i);
    }

    // Extract minimum priority vertex
    public int extractMin() {

        if (isEmpty()) {
            return -1;
        }

        int minVertex = heap[0];

        position[minVertex] = -1;

        size--;

        if (size > 0) {

            heap[0] = heap[size];

            position[heap[0]] = 0;

            bubbleDown(0);
        }

        return minVertex;
    }

    // Move element upward
    private void bubbleUp(int i) {

        while (i > 0) {

            int parent = (i - 1) / 2;

            if (priority[heap[i]] < priority[heap[parent]]) {

                swap(i, parent);

                i = parent;

            } else {
                break;
            }
        }
    }

    // Move element downward
    private void bubbleDown(int i) {

        while (true) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            int smallest = i;

            if (left < size &&
                    priority[heap[left]] < priority[heap[smallest]]) {

                smallest = left;
            }

            if (right < size &&
                    priority[heap[right]] < priority[heap[smallest]]) {

                smallest = right;
            }

            if (smallest != i) {

                swap(i, smallest);

                i = smallest;

            } else {
                break;
            }
        }
    }

    // Swap two heap elements
    private void swap(int i, int j) {

        int temp = heap[i];

        heap[i] = heap[j];

        heap[j] = temp;

        position[heap[i]] = i;

        position[heap[j]] = j;
    }

    // Get priority of a vertex
    public double getPriority(int vertex) {
        return priority[vertex];
    }

}
