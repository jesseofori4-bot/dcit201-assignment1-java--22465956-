/*
 * Name:  Jesse Kwame Atta Owiredu
 * Student ID:  22465956
 * Question: Q3 - Polymorphism (Intern)
 */
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
