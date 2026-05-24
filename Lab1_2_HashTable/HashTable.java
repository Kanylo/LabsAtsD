package Lab1_2_HashTable;

public class HashTable {
    private Trapezoid[] table;
    private boolean[] isDeleted;
    private int capacity;
    private int size;

    // Multiplication method constant: A = (sqrt(5) - 1) / 2
    private static final double A = (Math.sqrt(5) - 1) / 2;

    public HashTable(int capacity) {
        this.capacity = capacity;
        this.table = new Trapezoid[capacity];
        this.isDeleted = new boolean[capacity];
        this.size = 0;
    }

    private int hash(double key) {
        double temp = key * A;
        double fractional = temp - Math.floor(temp);
        return (int) Math.floor(capacity * fractional);
    }

    public boolean insert(Trapezoid trapezoid) {
        if (size >= capacity) {
            System.out.println("Hash Table is full!");
            return false;
        }

        double key = trapezoid.getArea();
        int homeBucket = hash(key);
        int bucket = homeBucket;

        for (int i = 0; i < capacity; i++) {
            int index = (bucket + i) % capacity;
            // We can insert if the slot is empty or marked as deleted
            if (table[index] == null) {
                table[index] = trapezoid;
                isDeleted[index] = false;
                size++;
                return true;
            } else if (isDeleted[index]) {
                table[index] = trapezoid;
                isDeleted[index] = false;
                size++;
                return true;
            }
        }
        return false;
    }

    public boolean delete(int index) {
        if (index < 0 || index >= capacity || table[index] == null || isDeleted[index]) {
            return false;
        }
        table[index] = null;
        isDeleted[index] = true;
        size--;
        return true;
    }

    public int getCapacity() {
        return capacity;
    }

    public Trapezoid get(int index) {
        if (index < 0 || index >= capacity || isDeleted[index]) {
            return null;
        }
        return table[index];
    }

    public void printTable() {
        System.out.println("=================== HASH TABLE ===================");
        for (int i = 0; i < capacity; i++) {
            if (table[i] != null) {
                System.out.printf("[%2d]: %s\n", i, table[i].toString());
            } else if (isDeleted[i]) {
                System.out.printf("[%2d]: <DELETED>\n", i);
            } else {
                System.out.printf("[%2d]: <EMPTY>\n", i);
            }
        }
        System.out.println("==================================================");
    }
}
