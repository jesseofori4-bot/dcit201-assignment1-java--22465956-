/*
 * Name:  Jesse Kwame Atta Owiredu
 * Student ID:  22465956
 * Question: Q3 - Polymorphism (Payroll)
 */
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + ".";
        }
        if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend.";
        }
        return e.getName() + " is on a fixed monthly salary.";
    }
}
