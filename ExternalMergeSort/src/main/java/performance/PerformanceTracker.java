package performance;

/**
 * Tracks sort, merge, and total pipeline timings in nanoseconds.
 */
public class PerformanceTracker {
    private long sortingTimeNanos;
    private long mergingTimeNanos;
    private long totalTimeNanos;

    public long getSortingTimeNanos() {
        return sortingTimeNanos;
    }

    public void setSortingTimeNanos(long sortingTimeNanos) {
        this.sortingTimeNanos = sortingTimeNanos;
    }

    public long getMergingTimeNanos() {
        return mergingTimeNanos;
    }

    public void setMergingTimeNanos(long mergingTimeNanos) {
        this.mergingTimeNanos = mergingTimeNanos;
    }

    public long getTotalTimeNanos() {
        return totalTimeNanos;
    }

    public void setTotalTimeNanos(long totalTimeNanos) {
        this.totalTimeNanos = totalTimeNanos;
    }

    /**
     * @param nanos elapsed nanoseconds
     * @return milliseconds with three decimals
     */
    public static String formatMillis(long nanos) {
        return String.format(java.util.Locale.US, "%.3f", nanos / 1_000_000.0);
    }
}
