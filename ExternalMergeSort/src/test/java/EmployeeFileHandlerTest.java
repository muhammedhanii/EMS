import io.EmployeeFileHandler;
import model.Employee;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
