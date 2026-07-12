import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * EmployeeReportGenerator
 *
 * Generates employee reports and statistics.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class EmployeeReportGenerator {

    /**
     * Generate complete employee report
     */
    public static void generateReport(EmployeeManager manager) {

        ArrayList<Employee> employees = manager.getEmployees();

        System.out.println("\n========== EMPLOYEE REPORT ==========\n");

        if (employees.isEmpty()) {

            System.out.println("No employee records available.");

            return;

        }

        System.out.println("Total Employees : " + manager.getEmployeeCount());

        System.out.printf("Total Salary    : ₹%.2f%n",
                manager.getTotalSalary());

        System.out.printf("Average Salary  : ₹%.2f%n",
                manager.getAverageSalary());

        System.out.println();

        displayHighestPaid(manager);

        displayLowestPaid(manager);

        departmentSummary(employees);

        System.out.println("\n=====================================\n");

    }

    /**
     * Highest paid employee
     */
    public static void displayHighestPaid(EmployeeManager manager) {

        Employee highest = manager.getHighestPaidEmployee();

        if (highest != null) {

            System.out.println("Highest Paid Employee");

            System.out.println("----------------------");

            System.out.println(highest.getReportData());

        }

    }

    /**
     * Lowest paid employee
     */
    public static void displayLowestPaid(EmployeeManager manager) {

        Employee lowest = manager.getLowestPaidEmployee();

        if (lowest != null) {

            System.out.println("Lowest Paid Employee");

            System.out.println("---------------------");

            System.out.println(lowest.getReportData());

        }

    }

    /**
     * Department-wise employee summary
     */
    public static void departmentSummary(ArrayList<Employee> employees) {

        System.out.println("\nDepartment Summary");

        System.out.println("------------------------------");

        HashMap<String, Integer> departmentCount = new HashMap<>();

        for (Employee employee : employees) {

            String department = employee.getDepartment();

            departmentCount.put(
                    department,
                    departmentCount.getOrDefault(department, 0) + 1
            );

        }

        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {

            System.out.printf("%-20s : %d Employee(s)%n",
                    entry.getKey(),
                    entry.getValue());

        }

    }

    /**
     * Position-wise employee summary
     */
    public static void positionSummary(ArrayList<Employee> employees) {

        System.out.println("\nPosition Summary");

        System.out.println("------------------------------");

        HashMap<String, Integer> positionCount = new HashMap<>();

        for (Employee employee : employees) {

            String position = employee.getPosition();

            positionCount.put(
                    position,
                    positionCount.getOrDefault(position, 0) + 1
            );

        }

        for (Map.Entry<String, Integer> entry : positionCount.entrySet()) {

            System.out.printf("%-20s : %d Employee(s)%n",
                    entry.getKey(),
                    entry.getValue());

        }

    }

    /**
     * Salary statistics
     */
    public static void salaryStatistics(EmployeeManager manager) {

        System.out.println("\n========== SALARY STATISTICS ==========\n");

        System.out.println("Total Employees : "
                + manager.getEmployeeCount());

        System.out.printf("Total Salary    : ₹%.2f%n",
                manager.getTotalSalary());

        System.out.printf("Average Salary  : ₹%.2f%n",
                manager.getAverageSalary());

        Employee highest = manager.getHighestPaidEmployee();

        Employee lowest = manager.getLowestPaidEmployee();

        if (highest != null) {

            System.out.printf("Highest Salary  : ₹%.2f (%s)%n",
                    highest.getSalary(),
                    highest.getName());

        }

        if (lowest != null) {

            System.out.printf("Lowest Salary   : ₹%.2f (%s)%n",
                    lowest.getSalary(),
                    lowest.getName());

        }

        System.out.println("\n=======================================\n");

    }

}