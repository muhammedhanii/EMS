package main;

import generator.EmployeeDataGenerator;
import io.EmployeeFileHandler;
import merge.KWayMergeEngine;
import model.Employee;
import performance.PerformanceTracker;
import sorting.ChunkSorter;
import utils.AppConstants;
import utils.DirectoryUtils;
import utils.RandomEmployeeDataProvider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Console entry point and interaction menu for the external merge sort application.
 */
public class ExternalMergeSortApplication {
    private final EmployeeDataGenerator dataGenerator;
    private final ChunkSorter chunkSorter;
    private final KWayMergeEngine mergeEngine;
    private final PerformanceTracker performanceTracker;

    private final Path dataDir;
    private final Path sortedDir;
    private final Path outputDir;

    private List<Path> lastSortedFiles = new ArrayList<>();

    /**
     * Creates application with project-root relative folders.
     */
    public ExternalMergeSortApplication() {
        this(Paths.get(AppConstants.DATA_DIR), Paths.get(AppConstants.SORTED_DIR), Paths.get(AppConstants.OUTPUT_DIR));
    }

    /**
     * Creates application with supplied folders.
     *
     * @param dataDir   data folder
     * @param sortedDir sorted folder
     * @param outputDir output folder
     */
    public ExternalMergeSortApplication(Path dataDir, Path sortedDir, Path outputDir) {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        this.dataGenerator = new EmployeeDataGenerator(fileHandler, new RandomEmployeeDataProvider());
        this.chunkSorter = new ChunkSorter(fileHandler, Employee.BY_ID_THEN_LAST_NAME);
        this.mergeEngine = new KWayMergeEngine(fileHandler, Employee.BY_ID_THEN_LAST_NAME);
        this.performanceTracker = new PerformanceTracker();
        this.dataDir = dataDir;
        this.sortedDir = sortedDir;
        this.outputDir = outputDir;
    }

    /**
     * Main entrypoint.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        ExternalMergeSortApplication app = new ExternalMergeSortApplication();
        app.runMenu();
    }

    /**
     * Runs interactive CLI menu.
     */
    public void runMenu() {
        try {
            DirectoryUtils.ensureDirectory(dataDir);
            DirectoryUtils.ensureDirectory(sortedDir);
            DirectoryUtils.ensureDirectory(outputDir);
        } catch (IOException e) {
            System.err.println("Failed to initialize directories: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Select option: ");
                String input = scanner.nextLine().trim();

                switch (input) {
                    case "1" -> generateData();
                    case "2" -> sortFiles();
                    case "3" -> mergeFiles();
                    case "4" -> runFullPipeline();
                    case "5" -> showPerformance();
                    case "6" -> {
                        running = false;
                        System.out.println("Exiting application. Goodbye.");
                    }
                    default -> System.out.println("Invalid option. Please select a number between 1 and 6.");
                }
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== External Merge Sort - Employee Records =====");
        System.out.println("1. Generate Data");
        System.out.println("2. Sort Files");
        System.out.println("3. Merge Files");
        System.out.println("4. Run Full Pipeline");
        System.out.println("5. Show Performance");
        System.out.println("6. Exit");
    }

    private void generateData() {
        try {
            dataGenerator.generate(dataDir, AppConstants.DEFAULT_FILE_COUNT, AppConstants.DEFAULT_RECORDS_PER_FILE);
            System.out.printf("Generated %d files with %d records each in %s%n",
                    AppConstants.DEFAULT_FILE_COUNT,
                    AppConstants.DEFAULT_RECORDS_PER_FILE,
                    dataDir.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Data generation failed: " + e.getMessage());
        }
    }

    private void sortFiles() {
        try {
            clearDirectory(sortedDir);
            long start = System.nanoTime();
            lastSortedFiles = chunkSorter.sortAll(dataDir, sortedDir);
            long end = System.nanoTime();

            performanceTracker.setSortingTimeNanos(end - start);
            System.out.printf("Sorted %d files into %s%n", lastSortedFiles.size(), sortedDir.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Sorting failed: " + e.getMessage());
        }
    }

    private void mergeFiles() {
        try {
            if (lastSortedFiles.isEmpty()) {
                lastSortedFiles = discoverSortedFiles();
            }

            if (lastSortedFiles.isEmpty()) {
                System.out.println("No sorted files found. Run option 2 first.");
                return;
            }

            Path outputFile = outputDir.resolve(AppConstants.OUTPUT_FILE_NAME);
            long start = System.nanoTime();
            mergeEngine.merge(lastSortedFiles, outputFile);
            long end = System.nanoTime();

            performanceTracker.setMergingTimeNanos(end - start);
            System.out.println("Merged files successfully to: " + outputFile.toAbsolutePath());
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Merging failed: " + e.getMessage());
        }
    }

    private void runFullPipeline() {
        long totalStart = System.nanoTime();
        generateData();
        sortFiles();
        mergeFiles();
        long totalEnd = System.nanoTime();
        performanceTracker.setTotalTimeNanos(totalEnd - totalStart);
        System.out.println("Full pipeline completed.");
    }

    private void showPerformance() {
        System.out.println("\n===== Performance Metrics =====");
        System.out.printf("Sorting time : %s ms%n", PerformanceTracker.formatMillis(performanceTracker.getSortingTimeNanos()));
        System.out.printf("Merging time : %s ms%n", PerformanceTracker.formatMillis(performanceTracker.getMergingTimeNanos()));

        long total = performanceTracker.getTotalTimeNanos();
        if (total == 0L) {
            total = performanceTracker.getSortingTimeNanos() + performanceTracker.getMergingTimeNanos();
        }
        System.out.printf("Total time   : %s ms%n", PerformanceTracker.formatMillis(total));
    }

    private List<Path> discoverSortedFiles() throws IOException {
        try (Stream<Path> stream = Files.list(sortedDir)) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().startsWith(AppConstants.SORTED_FILE_PREFIX))
                    .sorted()
                    .collect(Collectors.toList());
        }
    }

    private void clearDirectory(Path directory) throws IOException {
        if (Files.notExists(directory)) {
            return;
        }
        try (Stream<Path> stream = Files.list(directory)) {
            var iterator = stream.iterator();
            while (iterator.hasNext()) {
                Path path = iterator.next();
                if (Files.isRegularFile(path)) {
                    Files.delete(path);
                }
            }
        }
    }
}
