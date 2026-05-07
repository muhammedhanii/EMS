package utils;

/**
 * Application-wide constants.
 */
public final class AppConstants {

    private AppConstants() {
    }

    public static final int TOTAL_INPUT_FILES = 16;
    public static final int RECORDS_PER_FILE = 1000;

    public static final String DATA_DIR = "data";
    public static final String SORTED_DIR = "sorted";
    public static final String OUTPUT_DIR = "output";
    public static final String FINAL_OUTPUT_FILE = "final_sorted.txt";

    public static final String INPUT_FILE_PREFIX = "employees_";
    public static final String SORTED_FILE_PREFIX = "sorted_";
    public static final String FILE_EXTENSION = ".txt";
}
