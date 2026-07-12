import java.io.*;
import java.util.ArrayList;

/**
 * EmployeeFileHandler
 *
 * Handles file operations for Employee Management System.
 * Uses Java Serialization to save and load employee records.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class EmployeeFileHandler {

    private static final String FILE_NAME = "employees.dat";

    /**
     * Save employee list to file
     */
    public static void saveEmployees(ArrayList<Employee> employees) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            output.writeObject(employees);

            ValidationUtils.printSuccess(
                    "Employee data saved successfully.");

        } catch (IOException e) {

            ValidationUtils.printError(
                    "Unable to save employee data.");

            System.out.println("Reason: " + e.getMessage());

        }

    }

    /**
     * Load employee list from file
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Employee> loadEmployees() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println(
                    "No existing employee data found.");

            return new ArrayList<>();

        }

        try (ObjectInputStream input =
                     new ObjectInputStream(new FileInputStream(file))) {

            ArrayList<Employee> employees =
                    (ArrayList<Employee>) input.readObject();

            ValidationUtils.printSuccess(
                    employees.size() + " employee(s) loaded successfully.");

            return employees;

        } catch (IOException e) {

            ValidationUtils.printError(
                    "Error reading employee file.");

            System.out.println("Reason: " + e.getMessage());

        } catch (ClassNotFoundException e) {

            ValidationUtils.printError(
                    "Employee class not found.");

            System.out.println("Reason: " + e.getMessage());

        }

        return new ArrayList<>();

    }

    /**
     * Check whether data file exists
     */
    public static boolean fileExists() {

        File file = new File(FILE_NAME);

        return file.exists();

    }

    /**
     * Delete employee data file
     */
    public static boolean deleteDataFile() {

        File file = new File(FILE_NAME);

        if (file.exists()) {

            return file.delete();

        }

        return false;

    }

    /**
     * Display file information
     */
    public static void displayFileInfo() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {

            System.out.println("\nEmployee data file does not exist.");

            return;

        }

        System.out.println("\n========== FILE INFORMATION ==========");

        System.out.println("File Name : " + file.getName());

        System.out.println("Location  : " + file.getAbsolutePath());

        System.out.println("Size      : " + file.length() + " bytes");

        System.out.println("Readable  : " + file.canRead());

        System.out.println("Writable  : " + file.canWrite());

        System.out.println("======================================");

    }

}