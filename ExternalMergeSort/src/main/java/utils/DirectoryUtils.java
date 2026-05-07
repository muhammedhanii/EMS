package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Utility methods for folder creation and validation.
 */
public final class DirectoryUtils {

    private DirectoryUtils() {
    }

    /**
     * Ensures the directory exists.
     *
     * @param dir directory path
     * @throws IOException when creation fails
     */
    public static void ensureDirectory(Path dir) throws IOException {
        if (Files.notExists(dir)) {
            Files.createDirectories(dir);
        }
    }
}
