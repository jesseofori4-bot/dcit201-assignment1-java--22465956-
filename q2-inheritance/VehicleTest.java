/*
 * Name: Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q2 - Inheritance (VehicleTest)
 */
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
                new Taxi("GW-4410-23", 10.0, true),
                new IntercityBus("GT-8821-25", 45, 25.0, "STC"),
                new VipBus("GE-9001-26", 30, 40.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", v.calculateFare(20.0));
        }
    }
}

