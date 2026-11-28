package com.enset.strategy;

import com.enset.model.Transaction;
import com.enset.observer.Event;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoryStrategy implements NotificationStrategy {
    private final List<Transaction> history = new ArrayList<>();

    @Override
    public void handleNotification(Event event) {
        history.add(event.getTransaction());
        System.out.println("[HistoryStrategy] Transaction enregistrée dans l'historique (total : "
                + history.size() + ") -> " + event.getTransaction().getId());
    }

    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }
}