/*
 * Name: Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q3 - Polymorphism (Employee)
 */
public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Role: %s - Pay: GHS %.2f",
                staffId, name, getRole(), getRole(), calculatePay());
    }
}

