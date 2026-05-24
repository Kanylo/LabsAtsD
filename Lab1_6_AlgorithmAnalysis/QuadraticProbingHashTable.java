package Lab1_6_AlgorithmAnalysis;

public class QuadraticProbingHashTable {
    private Integer[] table;
    private int capacity;
    private int size;

    public QuadraticProbingHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Integer[capacity];
        this.size = 0;
    }

    public boolean insert(int key) {
        if (size >= capacity) return false;
        int home = key % capacity;
        if (home < 0) home += capacity;

        for (int i = 0; i < capacity; i++) {
            // Quadratic probing: (home + i + i^2) % capacity
            int idx = (home + i + i * i) % capacity;
            if (table[idx] == null) {
                table[idx] = key;
                size++;
                return true;
            }
        }
        return false;
    }

    public boolean search(int key) {
        int home = key % capacity;
        if (home < 0) home += capacity;

        for (int i = 0; i < capacity; i++) {
            int idx = (home + i + i * i) % capacity;
            if (table[idx] == null) {
                return false; // Stop searching at empty slot
            }
            if (table[idx] == key) {
                return true;
            }
        }
        return false;
    }
}
