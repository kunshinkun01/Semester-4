package com.stis.siakad.patterns.decorator;

public abstract class NotificationDecorator implements Notification {
    protected Notification wrapper;

    public NotificationDecorator(Notification notification) {
        this.wrapper = notification;
    }

    @Override
    public void send(String message) {
        wrapper.send(message);
    }
}
