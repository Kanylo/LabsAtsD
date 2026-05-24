package Lab1_5_SearchAlgorithms;

public class ArraySearch {

    // Sort students by GPA in-place using Insertion Sort
    public static void sortByGpa(Student[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            Student key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getGpa() > key.getGpa()) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Interpolation Search for a specific GPA key
    public static int interpolationSearch(Student[] arr, double key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && key >= arr[low].getGpa() && key <= arr[high].getGpa()) {
            if (low == high) {
                if (arr[low].getGpa() == key) return low;
                return -1;
            }

            // Interpolation formula
            double gpaRange = arr[high].getGpa() - arr[low].getGpa();
            if (gpaRange == 0) {
                if (arr[low].getGpa() == key) return low;
                return -1;
            }

            int pos = low + (int) (((key - arr[low].getGpa()) / gpaRange) * (high - low));

            // Boundaries check
            if (pos < low || pos > high) {
                return -1;
            }

            if (arr[pos].getGpa() == key) {
                return pos;
            }

            if (arr[pos].getGpa() < key) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return -1;
    }
}
