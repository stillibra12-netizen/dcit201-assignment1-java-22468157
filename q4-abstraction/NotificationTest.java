// Name: IBRAHIM LAWAL | Student ID: 22468157 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Programming I mid-semester lab assessment takes place tomorrow at 8:00 AM sharp in the Computer Science Lab. Please bring your student ID card and arrive 15 minutes early.";

        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Your assignment grades have been posted on Sakai."));
        service.add(new PushNotification("tok_abc123456789", "New lecture slides uploaded for Week 5."));
        service.add(new EmailNotification("invalid-email-address", "This notification should fail."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 09:00");
    }
}
