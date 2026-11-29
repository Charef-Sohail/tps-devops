package com.enset.tests;

import com.enset.model.Agent;
import com.enset.model.Transaction;
import com.enset.model.TransactionType;

public class TestLogAndCache {
    public static void main(String[] args) {
        Agent agent = new Agent("Agent-Cache");
        agent.addTransaction(Transaction.builder().id("T1").montant(1500).type(TransactionType.VENTE).build());
        agent.addTransaction(Transaction.builder().id("T2").montant(4200).type(TransactionType.ACHAT).build());

        System.out.println("\n--- Appel 1 : getMaxTransaction() (doit calculer) ---");
        System.out.println("Max 1 : " + agent.getMaxTransaction());

        System.out.println("\n--- Appel 2 : getMaxTransaction() (doit venir du cache) ---");
        System.out.println("Max 2 : " + agent.getMaxTransaction());

        System.out.println("\n--- Ajout d'une transaction plus grande (doit invalider le cache) ---");
        agent.addTransaction(Transaction.builder().id("T3").montant(9800).type(TransactionType.VENTE).build());

        System.out.println("\n--- Appel 3 : getMaxTransaction() (doit recalculer) ---");
        System.out.println("Max 3 : " + agent.getMaxTransaction());
    }
}