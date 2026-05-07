package generator;

import io.EmployeeFileHandler;
import model.Employee;
import utils.AppConstants;
import utils.DirectoryUtils;
import utils.RandomEmployeeDataProvider;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates employee input files for the external merge sort pipeline.
 */
public class EmployeeDataGenerator {
    private final EmployeeFileHandler fileHandler;
    private final RandomEmployeeDataProvider dataProvider;

    /**
     * Creates a generator with dependencies.
     *
     * @param fileHandler  file handler
     * @param dataProvider random employee data provider
     */
    public EmployeeDataGenerator(EmployeeFileHandler fileHandler, RandomEmployeeDataProvider dataProvider) {
        this.fileHandler = fileHandler;
        this.dataProvider = dataProvider;
    }

    /**
     * Generates input data files.
     *
     * @param dataDir        destination data folder
     * @param numberOfFiles  number of files to create
     * @param recordsPerFile records per file
     * @throws IOException when write fails
     */
    public void generate(Path dataDir, int numberOfFiles, int recordsPerFile) throws IOException {
        DirectoryUtils.ensureDirectory(dataDir);
        int nextId = 1;

        for (int fileIndex = 1; fileIndex <= numberOfFiles; fileIndex++) {
            List<Employee> employees = new ArrayList<>(recordsPerFile);
            for (int recordIndex = 0; recordIndex < recordsPerFile; recordIndex++) {
                Employee employee = new Employee(
                        nextId++,
                        dataProvider.randomFirstName(),
                        dataProvider.randomLastName(),
                        dataProvider.randomDepartment(),
                        dataProvider.randomSalary()
                );
                employees.add(employee);
            }

            Path outputFile = dataDir.resolve(String.format("%s%02d%s",
                    AppConstants.DATA_FILE_PREFIX,
                    fileIndex,
                    AppConstants.FILE_EXTENSION));
            fileHandler.writeEmployees(outputFile, employees);
        }
    }
}
