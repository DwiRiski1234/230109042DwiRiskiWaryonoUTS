package org.example.service.stub;

import org.example.service.NotificationService;

public class NotificationStub implements NotificationService {

    @Override
    public void sendEmail(String email, String subject, String message) {
        System.out.println("Email sent to " + email + " : " + subject);
    }

    @Override
    public void sendSMS(String phoneNumber, String message) {
        System.out.println("SMS sent to " + phoneNumber);
    }
}
