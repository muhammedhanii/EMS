package utils;

/**
 * Holds application-wide constants.
 */
public final class AppConstants {
    public static final int DEFAULT_FILE_COUNT = 16;
    public static final int DEFAULT_RECORDS_PER_FILE = 1000;

    public static final String DATA_DIR = "data";
    public static final String SORTED_DIR = "sorted";
    public static final String OUTPUT_DIR = "output";

    public static final String DATA_FILE_PREFIX = "employees_";
    public static final String SORTED_FILE_PREFIX = "sorted_";
    public static final String FILE_EXTENSION = ".txt";
    public static final String OUTPUT_FILE_NAME = "final_sorted.txt";

    private AppConstants() {
    }
}
