package com.enset.strategy;

import com.enset.model.Transaction;
import com.enset.model.TransactionType;
import com.enset.observer.Event;

public class ScoringStrategy implements NotificationStrategy {
    private double solde = 0.0;

    @Override
    public void handleNotification(Event event) {
        Transaction t = event.getTransaction();
        if (t.getType() == TransactionType.VENTE) {
            solde += t.getMontant();
        } else if (t.getType() == TransactionType.ACHAT) {
            solde -= t.getMontant();
        }
        System.out.println("[ScoringStrategy] Notification de '" + event.getAgentName()
                + "' (" + t.getType() + " : " + t.getMontant() + ") -> Nouveau solde = " + solde);
    }

    public double getSolde() {
        return solde;
    }
}