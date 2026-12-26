/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 4 - Abstraction
 */

public class Email extends Notification implements Schedulable {

    public Email(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int at = getRecipient().indexOf('@');

        return at >= 0 &&
                getRecipient().indexOf('.', at + 1) > at;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for " + dateTime);
    }
}