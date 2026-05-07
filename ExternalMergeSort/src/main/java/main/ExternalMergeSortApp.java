package main;

import generator.EmployeeDataGenerator;
import io.EmployeeFileService;
import merge.KWayMergeEngine;
import model.EmployeeComparators;
import performance.PerformanceTracker;
import sorting.ChunkSorter;
import utils.AppConstants;
import utils.DirectoryUtils;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

/**
 * Console entry point for the External Merge Sort application.
 */
public class ExternalMergeSortApp {

    private final Path projectRoot;
    private final Path dataDirectory;
    private final Path sortedDirectory;
    private final Path outputDirectory;
    private final Path finalOutputFile;

    private final EmployeeFileService fileService;
    private final EmployeeDataGenerator dataGenerator;
    private final ChunkSorter chunkSorter;
    private final KWayMergeEngine mergeEngine;
    private final PerformanceTracker performanceTracker;

    public ExternalMergeSortApp() {
        this.projectRoot = Paths.get("").toAbsolutePath();
        this.dataDirectory = projectRoot.resolve(AppConstants.DATA_DIR);
        this.sortedDirectory = projectRoot.resolve(AppConstants.SORTED_DIR);
        this.outputDirectory = projectRoot.resolve(AppConstants.OUTPUT_DIR);
        this.finalOutputFile = outputDirectory.resolve(AppConstants.FINAL_OUTPUT_FILE);

        this.fileService = new EmployeeFileService();
        this.dataGenerator = new EmployeeDataGenerator(fileService);
        this.chunkSorter = new ChunkSorter(fileService, EmployeeComparators.BY_ID_THEN_LAST_NAME);
        this.mergeEngine = new KWayMergeEngine(EmployeeComparators.BY_ID_THEN_LAST_NAME);
        this.performanceTracker = new PerformanceTracker();
    }

    public static void main(String[] args) {
        new ExternalMergeSortApp().run();
    }

    private void run() {
        try {
            DirectoryUtils.ensureBaseDirectories(projectRoot);
        } catch (IOException exception) {
            System.err.println("Failed to initialize directories: " + exception.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Select option: ");
                String input = scanner.nextLine().trim();

                try {
                    switch (input) {
                        case "7" -> generateData();
                        case "8" -> sortFiles();
                        case "9" -> mergeFiles();
                        case "10" -> runFullPipeline();
                        case "11" -> showPerformance();
                        case "12" -> {
                            running = false;
                            System.out.println("Exiting application.");
                        }
                        default -> System.out.println("Invalid option. Please select 7-12.");
                    }
                } catch (Exception exception) {
                    System.err.println("Operation failed: " + exception.getMessage());
                }
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("===== External Merge Sort CLI =====");
        System.out.println("7. Generate Data");
        System.out.println("8. Sort Files");
        System.out.println("9. Merge Files");
        System.out.println("10. Run Full Pipeline");
        System.out.println("11. Show Performance");
        System.out.println("12. Exit");
    }

    private void generateData() throws IOException {
        dataGenerator.generateDataFiles(dataDirectory, AppConstants.TOTAL_INPUT_FILES, AppConstants.RECORDS_PER_FILE);
        System.out.println("Generated " + AppConstants.TOTAL_INPUT_FILES + " files in: " + dataDirectory);
    }

    private void sortFiles() throws IOException {
        long start = System.nanoTime();
        List<Path> sortedFiles = chunkSorter.sortChunks(dataDirectory, sortedDirectory);
        long elapsed = System.nanoTime() - start;

        performanceTracker.setSortingNanos(elapsed);
        if (performanceTracker.getMergingNanos() > 0) {
            performanceTracker.setTotalNanos(performanceTracker.getSortingNanos() + performanceTracker.getMergingNanos());
        }

        System.out.println("Sorted " + sortedFiles.size() + " chunk files into: " + sortedDirectory);
    }

    private void mergeFiles() throws IOException {
        List<Path> sortedFiles = fileService.listTextFiles(sortedDirectory);
        if (sortedFiles.isEmpty()) {
            System.out.println("No sorted files found in: " + sortedDirectory);
            return;
        }

        long start = System.nanoTime();
        mergeEngine.merge(sortedFiles, finalOutputFile);
        long elapsed = System.nanoTime() - start;

        performanceTracker.setMergingNanos(elapsed);
        if (performanceTracker.getSortingNanos() > 0) {
            performanceTracker.setTotalNanos(performanceTracker.getSortingNanos() + performanceTracker.getMergingNanos());
        }

        System.out.println("Merged " + sortedFiles.size() + " files into: " + finalOutputFile);
    }

    private void runFullPipeline() throws IOException {
        long totalStart = System.nanoTime();

        generateData();

        long sortStart = System.nanoTime();
        List<Path> sortedFiles = chunkSorter.sortChunks(dataDirectory, sortedDirectory);
        long sortElapsed = System.nanoTime() - sortStart;
        performanceTracker.setSortingNanos(sortElapsed);

        long mergeStart = System.nanoTime();
        mergeEngine.merge(sortedFiles, finalOutputFile);
        long mergeElapsed = System.nanoTime() - mergeStart;
        performanceTracker.setMergingNanos(mergeElapsed);

        long totalElapsed = System.nanoTime() - totalStart;
        performanceTracker.setTotalNanos(totalElapsed);

        System.out.println("Full pipeline completed successfully.");
        System.out.println("Final output file: " + finalOutputFile);
    }

    private void showPerformance() {
        System.out.println("===== Performance Report =====");
        System.out.println(performanceTracker.formattedReport());
    }
}
