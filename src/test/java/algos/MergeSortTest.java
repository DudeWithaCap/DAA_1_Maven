package algos;

import algos.util.Metrics;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {
    private final Random rand = new Random(42);

    @Test
    void testSortedSmallArray() {
        int[] a = {5, 2, 9, 1, 3};
        MergeSort.sort(a);
        assertArrayEquals(new int[]{1, 2, 3, 5, 9}, a);
    }

    @Test
    void testRandomArrays() {
        for (int n = 1; n <= 1000; n += 137) {
            int[] a = rand.ints(n, -1000, 1000).toArray();
            int[] expected = Arrays.copyOf(a, a.length);
            Arrays.sort(expected);
            MergeSort.sort(a);
            assertArrayEquals(expected, a);
        }
    }

    @Test
    void testAlreadySorted() {
        int[] a = {1, 2, 3, 4, 5, 6};
        MergeSort.sort(a);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, a);
    }

    @Test
    void testMetricsRecorded() {
        int[] a = rand.ints(200, -1000, 1000).toArray();
        MergeSort.sort(a);
        assertTrue(Metrics.getComparisons() > 0);
        assertTrue(Metrics.getMaxDepth() > 0);
    }
}
