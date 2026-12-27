/*
 * Name:  Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q3 - Polymorphism (PayrollTest)
 */
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new SalariedEmployee("Akua Mensah", "STF-01", 4500.0),
                new HourlyEmployee("Yaw Owusu", "STF-02", 25.0, 175.0),
                new CommissionEmployee("Esi Darko", "STF-03", 1500.0, 20000.0, 0.05),
                new Intern("Kojo Tetteh", "STF-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        Employee sample = staff[0];
        System.out.printf("Bonus (10%% default) for %s: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%% custom) for %s: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample, 15.0));
    }
}
