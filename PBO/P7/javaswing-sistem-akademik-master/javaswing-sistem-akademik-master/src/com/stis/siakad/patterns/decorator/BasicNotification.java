package com.stis.siakad.patterns.decorator;

public class BasicNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[Dashboard] Notifikasi: " + message);
    }
}
