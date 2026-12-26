/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 4 - Abstraction
 */

public class Push extends Notification {

    public Push(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null &&
                getRecipient().startsWith("tok_") &&
                getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}