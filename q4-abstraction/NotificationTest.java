/*
 * Name: [Owusu-Afari Lois Afaribea]
 * Student ID: 22457456
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        SMS sms = new SMS("0241234567",
                "This is a long SMS message for testing the notification system. " +
                        "The message contains more than one hundred and sixty characters " +
                        "to demonstrate how the cost of sending multiple SMS messages " +
                        "is calculated by the system.");

        Email email = new Email("ama@example.com",
                "Your assignment has been received.");

        Push push = new Push("tok_12345678",
                "You have a new notification.");

        SMS invalidSMS = new SMS("12345", "Invalid recipient test.");

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSMS);

        System.out.println("SEND ALL NOTIFICATIONS");

        double total = service.sendAll();

        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("\nSCHEDULE ALL NOTIFICATIONS");

        service.scheduleAll("2026-12-27 10:00");
    }
}