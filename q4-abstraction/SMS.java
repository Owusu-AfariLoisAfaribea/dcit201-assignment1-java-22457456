/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 4 - Abstraction
 */

public class SMS extends Notification implements Schedulable {

    public SMS(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null &&
                getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}