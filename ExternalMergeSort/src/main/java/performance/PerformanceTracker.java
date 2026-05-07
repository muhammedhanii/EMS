package performance;

/**
 * Captures and reports pipeline execution timings.
 */
public class PerformanceTracker {

    private long sortingNanos;
    private long mergingNanos;
    private long totalNanos;

    public long getSortingNanos() {
        return sortingNanos;
    }

    public void setSortingNanos(long sortingNanos) {
        this.sortingNanos = sortingNanos;
    }

    public long getMergingNanos() {
        return mergingNanos;
    }

    public void setMergingNanos(long mergingNanos) {
        this.mergingNanos = mergingNanos;
    }

    public long getTotalNanos() {
        return totalNanos;
    }

    public void setTotalNanos(long totalNanos) {
        this.totalNanos = totalNanos;
    }

    public String formattedReport() {
        return "Sorting Time : " + formatNanos(sortingNanos) + System.lineSeparator() +
                "Merging Time : " + formatNanos(mergingNanos) + System.lineSeparator() +
                "Total Time   : " + formatNanos(totalNanos);
    }

    private String formatNanos(long nanos) {
        return String.format(java.util.Locale.US, "%.3f ms", nanos / 1_000_000.0);
    }
}
