package com.stis.siakad.patterns.decorator;

public class EmailDecorator extends NotificationDecorator {
    public EmailDecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[Email] Mengirim email: " + message);
    }
}
