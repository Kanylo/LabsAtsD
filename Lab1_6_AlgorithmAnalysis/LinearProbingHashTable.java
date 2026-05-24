package Lab1_6_AlgorithmAnalysis;

public class LinearProbingHashTable {
    private Integer[] table;
    private int capacity;
    private int size;

    public LinearProbingHashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Integer[capacity];
        this.size = 0;
    }

    public boolean insert(int key) {
        if (size >= capacity) return false;
        int home = key % capacity;
        if (home < 0) home += capacity;

        for (int i = 0; i < capacity; i++) {
            int idx = (home + i) % capacity;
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
            int idx = (home + i) % capacity;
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
