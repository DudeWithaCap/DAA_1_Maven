package algos.util;

public final class Metrics {
    private static final ThreadLocal<Integer> depth = ThreadLocal.withInitial(() -> 0);
    private static final ThreadLocal<Integer> maxDepth = ThreadLocal.withInitial(() -> 0);
    private static final ThreadLocal<Long> comparisons = ThreadLocal.withInitial(() -> 0L);

    private Metrics() {}

    public static void enter() {
        int d = depth.get() + 1;
        depth.set(d);
        if (d > maxDepth.get()) maxDepth.set(d);
    }

    public static void exit() {
        depth.set(depth.get() - 1);
    }

    public static void reset() {
        depth.set(0);
        maxDepth.set(0);
        comparisons.set(0L);
    }

    public static int getMaxDepth() {
        return maxDepth.get();
    }

    public static long getComparisons() {
        return comparisons.get();
    }

    public static void incComparisons(long c) {
        comparisons.set(comparisons.get() + c);
    }
}
