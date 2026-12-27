// Name: Caleb paa kwasi Cobbina | Student ID: 22439446 | Question: Q4 (Abstraction Test)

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
        int blocks = Math.max(1, (int) Math.ceil(len / 160.0));
        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}