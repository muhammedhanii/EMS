package io;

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
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * File I/O service for employee records.
 */
public class EmployeeFileService {

    /**
     * Reads employees from a file.
     *
     * @param filePath input file path.
     * @return list of employee records.
     * @throws IOException if read fails.
     */
    public List<Employee> readEmployees(Path filePath) throws IOException {
        List<Employee> records = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    records.add(Employee.fromCsv(line));
                }
            }
        }
        return records;
    }

    /**
     * Writes employee records to a file.
     *
     * @param filePath output file path.
     * @param employees employee list.
     * @throws IOException if write fails.
     */
    public void writeEmployees(Path filePath, List<Employee> employees) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            for (Employee employee : employees) {
                writer.write(employee.toCsv());
                writer.newLine();
            }
        }
    }

    /**
     * Returns sorted .txt files from directory.
     *
     * @param directory target directory.
     * @return list of files sorted by filename.
     * @throws IOException if listing fails.
     */
    public List<Path> listTextFiles(Path directory) throws IOException {
        try (Stream<Path> pathStream = Files.list(directory)) {
            return pathStream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .sorted(Comparator.comparing(path -> path.getFileName().toString()))
                    .collect(Collectors.toList());
        }
    }
}
