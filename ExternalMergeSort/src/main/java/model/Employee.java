package model;

/**
 * Domain model representing an employee record.
 */
public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private double salary;

    public Employee() {
    }

    public Employee(int employeeId, String firstName, String lastName, String department, double salary) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Converts the employee into a CSV line.
     *
     * @return CSV representation.
     */
    public String toCsv() {
        return employeeId + "," + firstName + "," + lastName + "," + department + "," + String.format(java.util.Locale.US, "%.2f", salary);
    }

    /**
     * Creates an employee from CSV.
     *
     * @param csvLine CSV line.
     * @return parsed employee.
     */
    public static Employee fromCsv(String csvLine) {
        String[] tokens = csvLine.split(",", -1);
        if (tokens.length != 5) {
            throw new IllegalArgumentException("Invalid employee CSV line: " + csvLine);
        }

        return new Employee(
                Integer.parseInt(tokens[0].trim()),
                tokens[1].trim(),
                tokens[2].trim(),
                tokens[3].trim(),
                Double.parseDouble(tokens[4].trim())
        );
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }
}
