// Name: Enoch Sarkodie Ofori
// Student ID: 22488969
// Question 4: Abstraction

public class EmailNotification extends Notification
        implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {

        String email = getRecipient();

        if (email == null) {
            return false;
        }

        int atPosition = email.indexOf("@");

        return atPosition > 0 &&
                email.indexOf(".", atPosition) > atPosition + 1 &&
                email.indexOf(".", atPosition) < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}