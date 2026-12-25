// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 4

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
        String number = getRecipient();
        if (number.length() != 10 || number.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < number.length(); i++) {
            if (!Character.isDigit(number.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int parts = getMessage().length() / 160;
        if (getMessage().length() % 160 != 0) {
            parts = parts + 1;
        }
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}