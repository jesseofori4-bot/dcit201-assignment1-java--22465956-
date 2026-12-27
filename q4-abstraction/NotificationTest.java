/*
 * Name: Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q4 - Abstraction (NotificationTest)
 */
public class NotificationTest {
    public static void main(String[] args) {
        String smsOver160 = "DCIT 201 Notice: Please remember to commit your Java files with clear messages, verify your README.md at the root, check your public GitHub repo in a private window, and upload the ZIP to Sakai before the deadline.";

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", smsOver160));
        service.add(new SmsNotification("241234567", "Invalid SMS recipient"));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab schedule updated."));
        service.add(new EmailNotification("not-an-email", "Invalid email recipient"));
        service.add(new PushNotification("tok_9876543210", "New announcement posted."));
        service.add(new PushNotification("tok_short", "Invalid push token"));

        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-26 09:00");

        // Uncomment to verify the compiler error for your README:
        // Notification n = new Notification("0241234567", "Test");
    }
}
