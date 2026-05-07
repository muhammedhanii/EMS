package sorting;

import io.EmployeeFileService;
import model.Employee;
import utils.AppConstants;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Handles chunk sorting phase of external merge sort.
 */
public class ChunkSorter {

    private final EmployeeFileService fileService;
    private final Comparator<Employee> comparator;

    public ChunkSorter(EmployeeFileService fileService, Comparator<Employee> comparator) {
        this.fileService = fileService;
        this.comparator = comparator;
    }

    /**
     * Sorts each input file independently and stores sorted chunks.
     *
     * @param dataDirectory input data directory.
     * @param sortedDirectory output sorted directory.
     * @return paths of sorted files.
     * @throws IOException if I/O fails.
     */
    public List<Path> sortChunks(Path dataDirectory, Path sortedDirectory) throws IOException {
        List<Path> inputFiles = fileService.listTextFiles(dataDirectory);
        List<Path> sortedFiles = new ArrayList<>(inputFiles.size());

        for (Path inputFile : inputFiles) {
            List<Employee> chunk = fileService.readEmployees(inputFile);
            Collections.sort(chunk, comparator);

            Path sortedFile = sortedDirectory.resolve(AppConstants.SORTED_FILE_PREFIX + inputFile.getFileName());
            fileService.writeEmployees(sortedFile, chunk);
            sortedFiles.add(sortedFile);
        }

        return sortedFiles;
    }
}
