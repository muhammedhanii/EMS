package model;

import java.util.Comparator;
import java.util.Objects;

/**
 * Represents a single employee record used by the external merge sort pipeline.
 */
public class Employee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private double salary;

    /**
     * Default constructor.
     */
    public Employee() {
    }

    /**
     * Full constructor.
     *
     * @param employeeId employee unique identifier
     * @param firstName  employee first name
     * @param lastName   employee last name
     * @param department employee department
     * @param salary     employee salary
     */
    public Employee(int employeeId, String firstName, String lastName, String department, double salary) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.salary = salary;
    }

    /**
     * Comparator by employee id then by last name.
     */
    public static final Comparator<Employee> BY_ID_THEN_LAST_NAME = Comparator
            .comparingInt(Employee::getEmployeeId)
            .thenComparing(Employee::getLastName, Comparator.nullsLast(String::compareToIgnoreCase));

    /**
     * Comparator by last name then by employee id.
     */
    public static final Comparator<Employee> BY_LAST_NAME_THEN_ID = Comparator
            .comparing(Employee::getLastName, Comparator.nullsLast(String::compareToIgnoreCase))
            .thenComparingInt(Employee::getEmployeeId);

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Employee employee)) {
            return false;
        }
        return employeeId == employee.employeeId
                && Double.compare(employee.salary, salary) == 0
                && Objects.equals(firstName, employee.firstName)
                && Objects.equals(lastName, employee.lastName)
                && Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, firstName, lastName, department, salary);
    }
}
