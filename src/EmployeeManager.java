import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * EmployeeManager
 *
 * Handles all CRUD operations for employees.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class EmployeeManager {

    private ArrayList<Employee> employees;
    private HashMap<String, Employee> employeeMap;

    /**
     * Constructor
     */
    public EmployeeManager() {

        employees = new ArrayList<>();
        employeeMap = new HashMap<>();

    }

    /**
     * Returns employee list
     */
    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    /**
     * Sets employee list
     */
    public void setEmployees(ArrayList<Employee> employees) {

        this.employees = employees;

        rebuildHashMap();

    }

    /**
     * Rebuild HashMap after loading from file
     */
    public void rebuildHashMap() {

        employeeMap.clear();

        for (Employee employee : employees) {

            employeeMap.put(employee.getId(), employee);

        }

    }

    /**
     * Add Employee
     */
    public boolean addEmployee(Employee employee) {

        if (employeeMap.containsKey(employee.getId())) {

            return false;

        }

        employees.add(employee);

        employeeMap.put(employee.getId(), employee);

        return true;

    }

    /**
     * Find Employee by ID
     */
    public Employee getEmployeeById(String id) {

        return employeeMap.get(id);

    }

    /**
     * Display All Employees
     */
    public void displayAllEmployees() {

        if (employees.isEmpty()) {

            System.out.println("\nNo employees available.");

            return;

        }

        System.out.println("\n================ EMPLOYEE LIST ================\n");

        System.out.printf("%-8s %-20s %-18s %-20s %-14s %-12s%n",
                "ID",
                "Name",
                "Department",
                "Position",
                "Salary",
                "Join Date");

        System.out.println("-----------------------------------------------------------------------------------------------");

        for (Employee employee : employees) {

            System.out.println(employee);

        }

        System.out.println("-----------------------------------------------------------------------------------------------");

    }
    
    /**
     * Search employees by name
     */
    public List<Employee> searchByName(String name) {

        List<Employee> results = new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                results.add(employee);

            }

        }

        return results;

    }

    /**
     * Search employees by department
     */
    public List<Employee> searchByDepartment(String department) {

        List<Employee> results = new ArrayList<>();

        for (Employee employee : employees) {

            if (employee.getDepartment().equalsIgnoreCase(department)) {

                results.add(employee);

            }

        }

        return results;

    }

    /**
     * Update employee details
     */
    public boolean updateEmployee(String id,
                                  String name,
                                  String department,
                                  String position,
                                  double salary) {

        Employee employee = employeeMap.get(id);

        if (employee == null) {

            return false;

        }

        employee.setName(name);
        employee.setDepartment(department);
        employee.setPosition(position);
        employee.setSalary(salary);

        return true;

    }

    /**
     * Delete employee
     */
    public boolean deleteEmployee(String id) {

        Employee employee = employeeMap.get(id);

        if (employee == null) {

            return false;

        }

        employees.remove(employee);

        employeeMap.remove(id);

        return true;

    }

    /**
     * Display search results
     */
    public void displaySearchResults(List<Employee> results) {

        if (results.isEmpty()) {

            System.out.println("\nNo matching employees found.");

            return;

        }

        System.out.println("\n============= SEARCH RESULTS =============\n");

        System.out.printf("%-8s %-20s %-18s %-20s %-14s %-12s%n",
                "ID",
                "Name",
                "Department",
                "Position",
                "Salary",
                "Join Date");

        System.out.println("-----------------------------------------------------------------------------------------------");

        for (Employee employee : results) {

            System.out.println(employee);

        }

        System.out.println("-----------------------------------------------------------------------------------------------");

    }

    /**
     * Total employees
     */
    public int getEmployeeCount() {

        return employees.size();

    }

    /**
     * Total salary expenditure
     */
    public double getTotalSalary() {

        double total = 0;

        for (Employee employee : employees) {

            total += employee.getSalary();

        }

        return total;

    }

    /**
     * Average salary
     */
    public double getAverageSalary() {

        if (employees.isEmpty()) {

            return 0;

        }

        return getTotalSalary() / employees.size();

    }

    /**
     * Highest paid employee
     */
    public Employee getHighestPaidEmployee() {

        if (employees.isEmpty()) {

            return null;

        }

        Employee highest = employees.get(0);

        for (Employee employee : employees) {

            if (employee.getSalary() > highest.getSalary()) {

                highest = employee;

            }

        }

        return highest;

    }

    /**
     * Lowest paid employee
     */
    public Employee getLowestPaidEmployee() {

        if (employees.isEmpty()) {

            return null;

        }

        Employee lowest = employees.get(0);

        for (Employee employee : employees) {

            if (employee.getSalary() < lowest.getSalary()) {

                lowest = employee;

            }

        }

        return lowest;

    }

}