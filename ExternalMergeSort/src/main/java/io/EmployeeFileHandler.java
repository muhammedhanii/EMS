package io;

import model.Employee;
import utils.NumberUtils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Handles employee record serialization and deserialization.
 */
public class EmployeeFileHandler {

    /**
     * Writes employees in CSV format to the target file.
     *
     * @param outputFile output file
     * @param employees  employees to write
     * @throws IOException when write fails
     */
    public void writeEmployees(Path outputFile, Collection<Employee> employees) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
            for (Employee employee : employees) {
                writer.write(toCsv(employee));
                writer.newLine();
            }
        }
    }

    /**
     * Reads all employees from a file.
     *
     * @param inputFile input file
     * @return parsed employee list
     * @throws IOException when read fails
     */
    public List<Employee> readEmployees(Path inputFile) throws IOException {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                employees.add(fromCsv(line));
            }
        }
        return employees;
    }

    /**
     * Parses one CSV line into an employee.
     *
     * @param line CSV line
     * @return employee object
     */
    public Employee fromCsv(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid employee record: " + line);
        }
        return new Employee(
                Integer.parseInt(parts[0].trim()),
                parts[1].trim(),
                parts[2].trim(),
                parts[3].trim(),
                NumberUtils.roundToTwoDecimals(Double.parseDouble(parts[4].trim()))
        );
    }

    /**
     * Converts employee to CSV line.
     *
     * @param employee employee record
     * @return csv representation
     */
    public String toCsv(Employee employee) {
        return employee.getEmployeeId() + ","
                + employee.getFirstName() + ","
                + employee.getLastName() + ","
                + employee.getDepartment() + ","
                + String.format(java.util.Locale.US, "%.2f", employee.getSalary());
    }
}
