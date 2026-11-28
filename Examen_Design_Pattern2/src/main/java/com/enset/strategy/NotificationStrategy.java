package com.enset.strategy;

import com.enset.observer.Event;

public interface NotificationStrategy {
    void handleNotification(Event event);
}