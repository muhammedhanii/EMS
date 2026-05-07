package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Utility methods for directory management.
 */
public final class DirectoryUtils {

    private DirectoryUtils() {
    }

    /**
     * Ensures that required data directories exist.
     *
     * @param projectRoot project root directory.
     * @throws IOException if directory creation fails.
     */
    public static void ensureBaseDirectories(Path projectRoot) throws IOException {
        Files.createDirectories(projectRoot.resolve(AppConstants.DATA_DIR));
        Files.createDirectories(projectRoot.resolve(AppConstants.SORTED_DIR));
        Files.createDirectories(projectRoot.resolve(AppConstants.OUTPUT_DIR));
    }
}
