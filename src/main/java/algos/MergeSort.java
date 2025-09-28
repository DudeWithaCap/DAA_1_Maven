package algos;

import algos.util.Metrics;

public class MergeSort {
    private static final int CUTOFF = 16;

    public static void sort(int[] a) {
        Metrics.reset();
        int[] temp = new int[a.length];
        mergeSort(a, temp, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int[] temp, int lo, int hi) {
        Metrics.enter();
        try {
            if (hi - lo + 1 <= CUTOFF) {
                insertionSort(a, lo, hi);
                return;
            }
            int mid = (lo + hi) >>> 1;
            mergeSort(a, temp, lo, mid);
            mergeSort(a, temp, mid + 1, hi);
            merge(a, temp, lo, mid, hi);
        } finally {
            Metrics.exit();
        }
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo && cmp(a[j], key) > 0) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    private static void merge(int[] a, int[] temp, int lo, int mid, int hi) {
        System.arraycopy(a, lo, temp, lo, hi - lo + 1);
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                a[k] = temp[j++];
            } else if (j > hi) {
                a[k] = temp[i++];
            } else if (cmp(temp[j], temp[i]) < 0) {
                a[k] = temp[j++];
            } else {
                a[k] = temp[i++];
            }
        }
    }

    private static int cmp(int x, int y) {
        Metrics.incComparisons(1);
        return Integer.compare(x, y);
    }
}
