package Lab1_4_SortingAlgorithms;

public class Sorter {

    // 1. Selection Sort: Sort by region alphabetically (mutates array)
    public static void selectionSort(Student[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getRegion().compareToIgnoreCase(arr[minIdx].getRegion()) < 0) {
                    minIdx = j;
                }
            }
            // Swap
            Student temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // 2. Index Sort: Returns a sorted array of indices, sorted by region, then city.
    // Does not mutate the original array.
    public static int[] indexSort(Student[] arr) {
        int n = arr.length;
        int[] indices = new int[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Use a simple Insertion Sort to sort the indices
        for (int i = 1; i < n; i++) {
            int key = indices[i];
            int j = i - 1;

            while (j >= 0 && compareStudents(arr[indices[j]], arr[key]) > 0) {
                indices[j + 1] = indices[j];
                j = j - 1;
            }
            indices[j + 1] = key;
        }
        return indices;
    }

    private static int compareStudents(Student s1, Student s2) {
        int comp = s1.getRegion().compareToIgnoreCase(s2.getRegion());
        if (comp != 0) {
            return comp;
        }
        return s1.getCity().compareToIgnoreCase(s2.getCity());
    }

    // 3. Top-down Merge Sort: Sort by region alphabetically (mutates array)
    public static void mergeSort(Student[] arr) {
        mergeSortRec(arr, 0, arr.length - 1);
    }

    private static void mergeSortRec(Student[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSortRec(arr, l, m);
            mergeSortRec(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private static void merge(Student[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        Student[] L = new Student[n1];
        Student[] R = new Student[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];

        int i = 0, j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            if (L[i].getRegion().compareToIgnoreCase(R[j].getRegion()) <= 0) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}
