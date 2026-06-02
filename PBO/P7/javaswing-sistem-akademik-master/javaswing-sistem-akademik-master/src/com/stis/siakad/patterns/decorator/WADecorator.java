package com.stis.siakad.patterns.decorator;

public class WADecorator extends NotificationDecorator {
    public WADecorator(Notification notification) {
        super(notification);
    }

    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("[WhatsApp] Mengirim pesan WA: " + message);
    }
}
