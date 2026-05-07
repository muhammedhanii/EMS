package sorting;

import io.EmployeeFileHandler;
import model.Employee;
import utils.AppConstants;
import utils.DirectoryUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Sorts each source input file in-memory and writes sorted chunk files.
 */
public class ChunkSorter {
    private final EmployeeFileHandler fileHandler;
    private final Comparator<Employee> comparator;

    /**
     * Creates chunk sorter.
     *
     * @param fileHandler employee file handler
     * @param comparator  comparator used for chunk sorting
     */
    public ChunkSorter(EmployeeFileHandler fileHandler, Comparator<Employee> comparator) {
        this.fileHandler = fileHandler;
        this.comparator = comparator;
    }

    /**
     * Sorts all input files and writes sorted chunks.
     *
     * @param dataDir   source input folder
     * @param sortedDir destination sorted folder
     * @return list of sorted files produced
     * @throws IOException when read or write fails
     */
    public List<Path> sortAll(Path dataDir, Path sortedDir) throws IOException {
        DirectoryUtils.ensureDirectory(sortedDir);

        List<Path> inputFiles;
        try (Stream<Path> stream = Files.list(dataDir)) {
            inputFiles = stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().startsWith(AppConstants.DATA_FILE_PREFIX))
                    .sorted()
                    .collect(Collectors.toList());
        }

        List<Path> sortedFiles = new ArrayList<>(inputFiles.size());
        int index = 1;
        for (Path input : inputFiles) {
            List<Employee> employees = fileHandler.readEmployees(input);
            Collections.sort(employees, comparator);

            Path sortedFile = sortedDir.resolve(String.format("%s%02d%s",
                    AppConstants.SORTED_FILE_PREFIX,
                    index++,
                    AppConstants.FILE_EXTENSION));
            fileHandler.writeEmployees(sortedFile, employees);
            sortedFiles.add(sortedFile);
        }

        return sortedFiles;
    }
}
