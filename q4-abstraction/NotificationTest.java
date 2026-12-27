// Name: Caleb paa kwasi Cobbina | Student ID: 22439446 | Question: Q4 (Abstraction Test)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(200) + " - End of campus alert.";
        service.add(new SmsNotification("0241234567", "Midterm starts at 8am."));
        service.add(new SmsNotification("0501112233", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Timetable updated."));
        service.add(new PushNotification("tok_device_98765", "New grade posted."));
        service.add(new EmailNotification("invalid-email", "Should fail."));
        service.add(new PushNotification("short", "Should fail."));

        double total = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n%n", total);

        service.scheduleAll("2026-12-28 08:00");
    }
}