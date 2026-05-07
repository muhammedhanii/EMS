package merge;

import model.Employee;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Performs K-way merge across sorted chunk files.
 */
public class KWayMergeEngine {

    private final Comparator<Employee> comparator;

    public KWayMergeEngine(Comparator<Employee> comparator) {
        this.comparator = comparator;
    }

    /**
     * Merges multiple sorted files into a single final sorted output file.
     *
     * @param sortedFiles sorted input files.
     * @param outputFile target final output file.
     * @throws IOException if I/O fails.
     */
    public void merge(List<Path> sortedFiles, Path outputFile) throws IOException {
        PriorityQueue<ReaderState> minHeap = new PriorityQueue<>(
                (left, right) -> comparator.compare(left.employee(), right.employee())
        );

        List<BufferedReader> readers = new ArrayList<>();

        try {
            for (Path sortedFile : sortedFiles) {
                BufferedReader reader = Files.newBufferedReader(sortedFile, StandardCharsets.UTF_8);
                readers.add(reader);

                String line = reader.readLine();
                if (line != null) {
                    minHeap.offer(new ReaderState(Employee.fromCsv(line), reader));
                }
            }

            try (BufferedWriter writer = Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8)) {
                while (!minHeap.isEmpty()) {
                    ReaderState smallest = minHeap.poll();
                    writer.write(smallest.employee().toCsv());
                    writer.newLine();

                    String nextLine = smallest.reader().readLine();
                    if (nextLine != null) {
                        minHeap.offer(new ReaderState(Employee.fromCsv(nextLine), smallest.reader()));
                    }
                }
            }
        } finally {
            for (BufferedReader reader : readers) {
                try {
                    reader.close();
                } catch (IOException exception) {
                    System.err.println("Failed to close reader during merge cleanup: " + exception.getMessage());
                }
            }
        }
    }

    private record ReaderState(Employee employee, BufferedReader reader) {
    }
}
