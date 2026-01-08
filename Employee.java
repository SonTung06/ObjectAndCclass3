package HomeWork.Oop3;
import java.util.Objects;
public class Employee {
    private String employeeId;
    private String name;
    private String position;
    private double salary;
    private String department;

    private static int nextId = 1;

    public Employee(String name, String position, double salary, String department) {
        this.employeeId = String.format("E%03d", nextId++);
        this.name = name;
        this.position = position;
        setSalary(salary);
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setSalary(double salary) {
        if (salary < CompanyConstants.MIN_SALARY ||
            salary > CompanyConstants.MAX_SALARY) {
            throw new IllegalArgumentException("Lương không hợp lệ");
        }
        this.salary = salary;
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void applyRaise(double percentage) {
        double newSalary = salary + salary * percentage / 100;
        setSalary(newSalary);
    }

    @Override
    public String toString() {
        return employeeId + " | " + name + " | " + position + " | "
                + salary + " | " + department;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return employeeId.equals(e.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }
}
