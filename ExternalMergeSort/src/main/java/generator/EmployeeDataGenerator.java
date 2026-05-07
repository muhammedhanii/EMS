package generator;

import io.EmployeeFileService;
import model.Employee;
import utils.AppConstants;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Generates synthetic employee data files.
 */
public class EmployeeDataGenerator {

    private static final String[] FIRST_NAMES = {
            "Liam", "Noah", "Oliver", "Emma", "Ava", "Sophia", "Mia", "James", "Lucas", "Ethan",
            "Amelia", "Charlotte", "Harper", "Benjamin", "Elijah", "Isabella", "Henry", "Alexander"
    };

    private static final String[] LAST_NAMES = {
            "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Wilson",
            "Moore", "Taylor", "Anderson", "Thomas", "Jackson", "White", "Harris", "Martin", "Thompson"
    };

    private static final String[] DEPARTMENTS = {
            "Engineering", "Finance", "HR", "Marketing", "Sales", "Operations", "IT", "Legal", "Support"
    };

    private final EmployeeFileService fileService;

    public EmployeeDataGenerator(EmployeeFileService fileService) {
        this.fileService = fileService;
    }

    /**
     * Generates input data files.
     *
     * @param dataDirectory target data directory.
     * @param fileCount number of files.
     * @param recordsPerFile records per file.
     * @throws IOException if write fails.
     */
    public void generateDataFiles(Path dataDirectory, int fileCount, int recordsPerFile) throws IOException {
        int employeeId = 100000;

        for (int fileIndex = 1; fileIndex <= fileCount; fileIndex++) {
            List<Employee> employees = new ArrayList<>(recordsPerFile);

            for (int recordIndex = 0; recordIndex < recordsPerFile; recordIndex++) {
                employees.add(generateEmployee(employeeId++));
            }

            Path outputFile = dataDirectory.resolve(
                    AppConstants.INPUT_FILE_PREFIX + fileIndex + AppConstants.FILE_EXTENSION
            );

            fileService.writeEmployees(outputFile, employees);
        }
    }

    private Employee generateEmployee(int employeeId) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        String department = DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
        double salary = random.nextDouble(35_000.00, 180_000.00);

        return new Employee(employeeId, firstName, lastName, department, salary);
    }
}
