import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Employee class represents an employee in the Employee Management System.
 * Implements Serializable for file persistence.
 *
 * Author: Tejasri Konidena
 * Internship: Developers Arena - Java Intern
 */
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private Date joinDate;

    /**
     * Constructor
     */
    public Employee(String id, String name, String department,
                    String position, double salary, Date joinDate) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.joinDate = joinDate;
    }

    // =========================
    // Getters
    // =========================

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    // =========================
    // Setters
    // =========================

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    /**
     * Returns employee details in formatted form.
     */
    @Override
    public String toString() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        return String.format(
                "%-8s %-20s %-18s %-20s ₹%-12.2f %-12s",
                id,
                name,
                department,
                position,
                salary,
                sdf.format(joinDate)
        );
    }

    /**
     * Returns formatted data for reports.
     */
    public String getReportData() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        return "Employee ID : " + id +
                "\nName        : " + name +
                "\nDepartment  : " + department +
                "\nPosition    : " + position +
                "\nSalary      : ₹" + String.format("%.2f", salary) +
                "\nJoin Date   : " + sdf.format(joinDate) +
                "\n-------------------------------------------";
    }
}