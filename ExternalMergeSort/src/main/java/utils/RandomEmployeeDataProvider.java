package utils;

import java.util.List;
import java.util.Random;

/**
 * Provides realistic random employee attributes.
 */
public class RandomEmployeeDataProvider {
    private static final List<String> FIRST_NAMES = List.of(
            "Liam", "Noah", "Emma", "Olivia", "Ava", "Sophia", "James", "Mia", "Ethan", "Amelia",
            "Isabella", "Lucas", "Harper", "Benjamin", "Charlotte", "Henry", "Elijah", "Aisha", "Mason", "Layla"
    );

    private static final List<String> LAST_NAMES = List.of(
            "Smith", "Johnson", "Brown", "Taylor", "Anderson", "Thomas", "Jackson", "White", "Harris", "Martin",
            "Thompson", "Moore", "Clark", "Lewis", "Hall", "Walker", "Allen", "Young", "King", "Wright"
    );

    private static final List<String> DEPARTMENTS = List.of(
            "Engineering", "Finance", "Human Resources", "Marketing", "Sales", "Operations", "Legal", "Support"
    );

    private final Random random;

    /**
     * Creates a provider with a random seed.
     */
    public RandomEmployeeDataProvider() {
        this(new Random());
    }

    /**
     * Creates a provider with supplied random generator.
     *
     * @param random random generator
     */
    public RandomEmployeeDataProvider(Random random) {
        this.random = random;
    }

    public String randomFirstName() {
        return FIRST_NAMES.get(random.nextInt(FIRST_NAMES.size()));
    }

    public String randomLastName() {
        return LAST_NAMES.get(random.nextInt(LAST_NAMES.size()));
    }

    public String randomDepartment() {
        return DEPARTMENTS.get(random.nextInt(DEPARTMENTS.size()));
    }

    public double randomSalary() {
        double min = 35_000;
        double max = 180_000;
        return NumberUtils.roundToTwoDecimals(min + (max - min) * random.nextDouble());
    }
}
