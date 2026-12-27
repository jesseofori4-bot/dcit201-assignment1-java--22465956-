/*
 * Name: Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q1 - Encapsulation (WalletTest)
 */
public class WalletTest {
    public static void main(String[] args) {

        try {
            new MoMoWallet("Kofi Mensah", "2451234567", "1234");
            System.out.println("FAIL: Invalid phone accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }


        try {
            new MoMoWallet("Kofi Mensah", "0245123456", "12a4");
            System.out.println("FAIL: Invalid PIN accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0245555567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0541112233", "4321");

        System.out.println("Valid deposit: " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(100.0, "9999"));
        System.out.println("Withdraw > balance: " + ama.withdraw(9000.0, "1234"));
        System.out.println("Withdraw 3000 (ok): " + ama.withdraw(3000.0, "1234"));
        System.out.println("Withdraw 2500 (breaks daily limit): " + ama.withdraw(2500.0, "1234"));

        System.out.println("Transfer 1500 to Kwame: " + ama.transfer(kwame, 1500.0, "1234"));
        System.out.println("Transfer to self (should fail): " + ama.transfer(ama, 100.0, "1234"));
        System.out.println("Transfer to null (should fail): " + ama.transfer(null, 100.0, "1234"));

        System.out.println("Change PIN wrong old PIN: " + ama.changePin("0000", "2222"));
        System.out.println("Change PIN invalid new PIN: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN valid: " + ama.changePin("1234", "2222"));

        System.out.println(ama);
        System.out.println(kwame);
    }
}
