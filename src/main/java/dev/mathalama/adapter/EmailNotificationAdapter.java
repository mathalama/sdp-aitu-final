package dev.mathalama.adapter;

public class EmailNotificationAdapter implements NotificationSender {

    private final LegacyEmailService emailService;

    public EmailNotificationAdapter(LegacyEmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void send(String userEmail, String message) {
        emailService.sendEmail(userEmail, message);
    }
}
