package model;

import java.util.Comparator;

/**
 * Comparator definitions for Employee sorting behavior.
 */
public final class EmployeeComparators {

    private EmployeeComparators() {
    }

    public static final Comparator<Employee> BY_ID = Comparator.comparingInt(Employee::getEmployeeId);

    public static final Comparator<Employee> BY_LAST_NAME_THEN_ID_THEN_DETAILS =
            Comparator.comparing(Employee::getLastName)
                    .thenComparingInt(Employee::getEmployeeId)
                    .thenComparing(Employee::getFirstName)
                    .thenComparing(Employee::getDepartment)
                    .thenComparingDouble(Employee::getSalary);

    public static final Comparator<Employee> BY_ID_THEN_LAST_NAME_THEN_DETAILS =
            Comparator.comparingInt(Employee::getEmployeeId)
                    .thenComparing(Employee::getLastName)
                    .thenComparing(Employee::getFirstName)
                    .thenComparing(Employee::getDepartment)
                    .thenComparingDouble(Employee::getSalary);
}
