package com.enset.strategy;

import com.enset.observer.Event;

public class DefaultStrategy implements NotificationStrategy {
    @Override
    public void handleNotification(Event event) {
        System.out.println("[DefaultStrategy] Notification reçue de '" + event.getAgentName()
                + "' -> " + event.getTransaction());
    }
}