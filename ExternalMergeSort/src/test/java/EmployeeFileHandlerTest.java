import io.EmployeeFileHandler;
import model.Employee;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Basic tests for employee CSV serialization.
 */
class EmployeeFileHandlerTest {

    @Test
    void shouldSerializeAndParseEmployeeRecord() {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        Employee employee = new Employee(101, "Emma", "Taylor", "Engineering", 95000.50);

        String line = fileHandler.toCsv(employee);
        Employee parsed = fileHandler.fromCsv(line);

        assertEquals(employee, parsed);
    }

    @Test
    void shouldThrowForInvalidCsvRecord() {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        assertThrows(IllegalArgumentException.class, () -> fileHandler.fromCsv("1,John"));
    }

    @Test
    void shouldReadAndWriteMultipleEmployees() throws IOException {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        List<Employee> employees = List.of(
                new Employee(1, "Liam", "Smith", "Engineering", 85000.00),
                new Employee(2, "Emma", "Brown", "Finance", 78000.75)
        );

        Path tempFile = Files.createTempFile("employees", ".txt");
        try {
            fileHandler.writeEmployees(tempFile, employees);
            List<Employee> loaded = fileHandler.readEmployees(tempFile);
            assertEquals(employees, loaded);
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    @Test
    void shouldSkipBlankLinesWhenReading() throws IOException {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        Path tempFile = Files.createTempFile("employees-blank-lines", ".txt");
        try {
            Files.writeString(tempFile, "\n1,Noah,White,Sales,55000.00\n\n");
            List<Employee> loaded = fileHandler.readEmployees(tempFile);
            assertEquals(1, loaded.size());
            assertEquals(1, loaded.get(0).getEmployeeId());
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    @Test
    void shouldThrowForInvalidNumericFields() {
        EmployeeFileHandler fileHandler = new EmployeeFileHandler();
        assertThrows(NumberFormatException.class, () ->
                fileHandler.fromCsv("abc,John,Doe,Engineering,80000.00"));
        assertThrows(NumberFormatException.class, () ->
                fileHandler.fromCsv("1,John,Doe,Engineering,not-a-number"));
    }
}
