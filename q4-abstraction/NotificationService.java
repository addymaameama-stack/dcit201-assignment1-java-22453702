// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<Notification>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n instanceof Schedulable s && n.isValidRecipient()) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}

