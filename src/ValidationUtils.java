/**
 * ValidationUtils
 *
 * Contains validation methods used throughout the
 * Employee Management System.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class ValidationUtils {

    /**
     * Validate Employee ID
     * Format: E001, EMP101, etc.
     */
    public static boolean isValidEmployeeId(String id) {

        return id != null
                && !id.trim().isEmpty()
                && id.matches("[A-Za-z0-9]+");

    }

    /**
     * Validate Employee Name
     */
    public static boolean isValidName(String name) {

        return name != null
                && !name.trim().isEmpty()
                && name.matches("[A-Za-z ]+");

    }

    /**
     * Validate Department
     */
    public static boolean isValidDepartment(String department) {

        return department != null
                && !department.trim().isEmpty();

    }

    /**
     * Validate Position
     */
    public static boolean isValidPosition(String position) {

        return position != null
                && !position.trim().isEmpty();

    }

    /**
     * Validate Salary
     */
    public static boolean isValidSalary(double salary) {

        return salary >= 0;

    }

    /**
     * Validate Menu Choice
     */
    public static boolean isValidMenuChoice(int choice,
                                            int min,
                                            int max) {

        return choice >= min && choice <= max;

    }

    /**
     * Validate Search Text
     */
    public static boolean isValidSearchText(String text) {

        return text != null
                && !text.trim().isEmpty();

    }

    /**
     * Check Empty String
     */
    public static boolean isNotEmpty(String value) {

        return value != null
                && !value.trim().isEmpty();

    }

    /**
     * Print Validation Error
     */
    public static void printError(String message) {

        System.out.println("❌ " + message);

    }

    /**
     * Print Success Message
     */
    public static void printSuccess(String message) {

        System.out.println("✅ " + message);

    }

}
