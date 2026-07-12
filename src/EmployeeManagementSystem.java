import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Employee Management System
 *
 * Main application class.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class EmployeeManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);

    private static EmployeeManager manager = new EmployeeManager();

    public static void main(String[] args) {

        manager.setEmployees(EmployeeFileHandler.loadEmployees());

        int choice;

        do {

            displayMenu();

            choice = getIntegerInput();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    manager.displayAllEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;

                case 6:
                	generateReports();
                    break;

                case 7:
                    EmployeeFileHandler.saveEmployees(
                            manager.getEmployees());
                    break;

                case 8:
                    manager.setEmployees(
                            EmployeeFileHandler.loadEmployees());
                    break;

                case 9:
                    System.out.println("\nThank you for using Employee Management System.");
                    break;

                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 9);

        scanner.close();

    }

    /**
     * Display Main Menu
     */
    private static void displayMenu() {

        System.out.println("\n==============================================");
        System.out.println("      EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Generate Reports");
        System.out.println("7. Save Employees");
        System.out.println("8. Load Employees");
        System.out.println("9. Exit");

        System.out.println("==============================================");

        System.out.print("Enter your choice : ");

    }

    /**
     * Read Integer Safely
     */
    private static int getIntegerInput() {

        while (true) {

            try {

                int value = Integer.parseInt(scanner.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid number : ");

            }

        }

    }

    /**
     * Add Employee
     */
    private static void addEmployee() {

        System.out.println("\n========== ADD EMPLOYEE ==========\n");

        System.out.print("Employee ID : ");
        String id = scanner.nextLine();

        if (!ValidationUtils.isValidEmployeeId(id)) {

            ValidationUtils.printError("Invalid Employee ID.");

            return;

        }

        if (manager.getEmployeeById(id) != null) {

            ValidationUtils.printError("Employee ID already exists.");

            return;

        }

        System.out.print("Employee Name : ");
        String name = scanner.nextLine();

        if (!ValidationUtils.isValidName(name)) {

            ValidationUtils.printError("Invalid Name.");

            return;

        }

        System.out.print("Department : ");
        String department = scanner.nextLine();

        System.out.print("Position : ");
        String position = scanner.nextLine();

        System.out.print("Salary : ");

        double salary;

        try {

            salary = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {

            ValidationUtils.printError("Invalid Salary.");

            return;

        }

        if (!ValidationUtils.isValidSalary(salary)) {

            ValidationUtils.printError("Salary cannot be negative.");

            return;

        }

        System.out.print("Join Date (dd-MM-yyyy) : ");

        String dateString = scanner.nextLine();

        Date joinDate;

        try {

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

            joinDate = sdf.parse(dateString);

        } catch (ParseException e) {

            ValidationUtils.printError("Invalid Date Format.");

            return;

        }

        Employee employee = new Employee(
                id,
                name,
                department,
                position,
                salary,
                joinDate
        );

        if (manager.addEmployee(employee)) {

            ValidationUtils.printSuccess(
                    "Employee Added Successfully.");

        } else {

            ValidationUtils.printError(
                    "Unable to Add Employee.");

        }

    }
    
    /**
     * Search Employee
     */
    private static void searchEmployee() {

        System.out.println("\n========== SEARCH EMPLOYEE ==========");

        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Department");

        System.out.print("Enter choice : ");

        int choice = getIntegerInput();

        switch (choice) {

            case 1:

                System.out.print("Enter Employee ID : ");

                String id = scanner.nextLine();

                Employee employee = manager.getEmployeeById(id);

                if (employee != null) {

                    System.out.println();

                    System.out.printf("%-8s %-20s %-18s %-20s %-14s %-12s%n",
                            "ID",
                            "Name",
                            "Department",
                            "Position",
                            "Salary",
                            "Join Date");

                    System.out.println("-----------------------------------------------------------------------------------------------");

                    System.out.println(employee);

                } else {

                    ValidationUtils.printError("Employee not found.");

                }

                break;

            case 2:

                System.out.print("Enter Employee Name : ");

                String name = scanner.nextLine();

                List<Employee> nameResults =
                        manager.searchByName(name);

                manager.displaySearchResults(nameResults);

                break;

            case 3:

                System.out.print("Enter Department : ");

                String department = scanner.nextLine();

                List<Employee> departmentResults =
                        manager.searchByDepartment(department);

                manager.displaySearchResults(departmentResults);

                break;

            default:

                ValidationUtils.printError("Invalid Choice.");

        }

    }

    /**
     * Update Employee
     */
    private static void updateEmployee() {

        System.out.println("\n========== UPDATE EMPLOYEE ==========\n");

        System.out.print("Enter Employee ID : ");

        String id = scanner.nextLine();

        Employee employee = manager.getEmployeeById(id);

        if (employee == null) {

            ValidationUtils.printError("Employee not found.");

            return;

        }

        System.out.print("New Name : ");

        String name = scanner.nextLine();

        System.out.print("New Department : ");

        String department = scanner.nextLine();

        System.out.print("New Position : ");

        String position = scanner.nextLine();

        System.out.print("New Salary : ");

        double salary;

        try {

            salary = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {

            ValidationUtils.printError("Invalid Salary.");

            return;

        }

        boolean updated = manager.updateEmployee(
                id,
                name,
                department,
                position,
                salary
        );

        if (updated) {

            ValidationUtils.printSuccess(
                    "Employee Updated Successfully.");

        } else {

            ValidationUtils.printError(
                    "Unable to Update Employee.");

        }

    }

    /**
     * Delete Employee
     */
    private static void deleteEmployee() {

        System.out.println("\n========== DELETE EMPLOYEE ==========\n");

        System.out.print("Enter Employee ID : ");

        String id = scanner.nextLine();

        boolean deleted = manager.deleteEmployee(id);

        if (deleted) {

            ValidationUtils.printSuccess(
                    "Employee Deleted Successfully.");

        } else {

            ValidationUtils.printError(
                    "Employee not found.");

        }

    }
    
    /**
     * Generate Reports Menu
     */
    private static void generateReports() {

        if (manager.getEmployeeCount() == 0) {

            ValidationUtils.printError("No employee records available.");

            return;

        }

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE REPORTS ==========");

            System.out.println("1. Complete Employee Report");
            System.out.println("2. Salary Statistics");
            System.out.println("3. Department Summary");
            System.out.println("4. Position Summary");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice : ");

            choice = getIntegerInput();

            switch (choice) {

                case 1:

                    EmployeeReportGenerator.generateReport(manager);

                    break;

                case 2:

                    EmployeeReportGenerator.salaryStatistics(manager);

                    break;

                case 3:

                    EmployeeReportGenerator.departmentSummary(
                            manager.getEmployees());

                    break;

                case 4:

                    EmployeeReportGenerator.positionSummary(
                            manager.getEmployees());

                    break;

                case 5:

                    System.out.println("Returning to Main Menu...");

                    break;

                default:

                    ValidationUtils.printError("Invalid choice.");

            }

        } while (choice != 5);

    }
    
}


