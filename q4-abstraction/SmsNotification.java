// Name: IBRAHIM LAWAL | Student ID: 22468157 | Question 4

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
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        int segments = (len == 0) ? 1 : (int) Math.ceil(len / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "[SMS] Scheduled for " + dateTime + " -> To: " + getRecipient();
    }
}
