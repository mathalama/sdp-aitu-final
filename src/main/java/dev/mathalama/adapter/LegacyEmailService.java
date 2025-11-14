package dev.mathalama.adapter;

public class LegacyEmailService {
    public void sendEmail(String to, String body) {
        System.out.println("[LegacyEmailService] Sending email to "
                + to + " with body: " + body);
    }
}
