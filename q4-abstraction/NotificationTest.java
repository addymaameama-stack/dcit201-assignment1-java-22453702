// Name: Addy Maame Ama Boakyewaa
// Student ID: 22453702
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, this is a reminder that registration for the second semester closes on Friday. "
                + "Please log in to the student portal, register all your courses and confirm your registration before the deadline.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("addymaameama@gmail.com", "Your exam timetable is now available."));
        service.add(new PushNotification("tok_abc12345", "Class cancelled today."));
        service.add(new SmsNotification("12345", "Fees are due."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-11 08:00");
    }
}