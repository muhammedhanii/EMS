package merge;

import io.EmployeeFileHandler;
import model.Employee;
import utils.DirectoryUtils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Performs k-way merge over sorted files using a priority queue.
 */
public class KWayMergeEngine {
    private final EmployeeFileHandler fileHandler;
    private final Comparator<Employee> comparator;

    /**
     * Creates merge engine.
     *
     * @param fileHandler employee file handler
     * @param comparator  comparator used for final ordering
     */
    public KWayMergeEngine(EmployeeFileHandler fileHandler, Comparator<Employee> comparator) {
        this.fileHandler = fileHandler;
        this.comparator = comparator;
    }

    /**
     * Merges sorted chunk files into one final sorted file.
     *
     * @param sortedFiles sorted files list
     * @param outputFile  final merged output
     * @throws IOException when I/O fails
     */
    public void merge(List<Path> sortedFiles, Path outputFile) throws IOException {
        if (sortedFiles == null || sortedFiles.isEmpty()) {
            throw new IllegalArgumentException("No sorted files provided for merge.");
        }

        Path parent = outputFile.getParent();
        if (parent != null) {
            DirectoryUtils.ensureDirectory(parent);
        }

        List<BufferedReader> readers = new ArrayList<>(sortedFiles.size());
        PriorityQueue<QueueNode> minHeap = new PriorityQueue<>(Comparator.comparing(QueueNode::employee, comparator));

        try {
            for (Path sortedFile : sortedFiles) {
                BufferedReader reader = Files.newBufferedReader(sortedFile);
                readers.add(reader);
                String line = reader.readLine();
                if (line != null && !line.isBlank()) {
                    minHeap.add(new QueueNode(fileHandler.fromCsv(line), reader));
                }
            }

            try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
                while (!minHeap.isEmpty()) {
                    QueueNode node = minHeap.poll();
                    writer.write(fileHandler.toCsv(node.employee()));
                    writer.newLine();

                    String nextLine = node.reader().readLine();
                    if (nextLine != null && !nextLine.isBlank()) {
                        minHeap.add(new QueueNode(fileHandler.fromCsv(nextLine), node.reader()));
                    }
                }
            }
        } finally {
            IOException closeException = null;
            for (BufferedReader reader : readers) {
                try {
                    reader.close();
                } catch (IOException ex) {
                    if (closeException == null) {
                        closeException = ex;
                    } else {
                        closeException.addSuppressed(ex);
                    }
                }
            }
            if (closeException != null) {
                throw closeException;
            }
        }
    }

    private record QueueNode(Employee employee, BufferedReader reader) {
    }
}
