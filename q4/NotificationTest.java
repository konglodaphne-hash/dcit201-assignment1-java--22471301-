package q4;
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 lab submission closes tomorrow at 11:59 PM on Sakai. "
                + "Please ensure your public GitHub repository is verified and your ZIP contains README.md and q1-q4.";

        service.add(new SmsNotification("0244678265", "Lecture starts at 8:30 AM in JQB."));
        service.add(new SmsNotification("0507630384", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Timetable update for Semester 1."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New announcement posted in DCIT 201."));
        service.add(new EmailNotification("invalid-email", "This should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total Valid Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-25 08:00");
    }
}
