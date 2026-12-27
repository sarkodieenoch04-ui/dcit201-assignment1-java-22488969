// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 4: Abstraction Testing

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination results are now available. Please log in to your student portal to check them."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your registration was successful."
        );

        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This message has an invalid phone number."
        );

        Notification longSms = new SmsNotification(
                "0551234567",
                "This is a very long SMS message designed to test the notification system and check whether messages longer than one hundred and sixty characters are charged correctly. The system should calculate the cost based on the number of message parts."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        double totalCost = service.sendAll();

        System.out.printf(
                "\nTotal Notification Cost: GHS %.2f%n",
                totalCost
        );

        service.scheduleAll("2026-12-28 10:00 AM");
    }
}