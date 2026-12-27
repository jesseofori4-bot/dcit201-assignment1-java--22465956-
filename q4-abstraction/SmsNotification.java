/*
 * Name: Jesse Kwame Atta Owiredu
 * Student ID: 22465956
 * Question: Q4 - Abstraction (SmsNotification)
 */
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage() == null ? 0 : getMessage().length();
        int segments = Math.max(1, (len + 159) / 160);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}

