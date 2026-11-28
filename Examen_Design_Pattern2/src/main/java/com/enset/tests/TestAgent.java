package com.enset.tests;

import com.enset.model.Agent;
import com.enset.model.Transaction;
import com.enset.model.TransactionType;
import com.enset.strategy.HistoryStrategy;
import com.enset.strategy.ScoringStrategy;

public class TestAgent {
    public static void main(String[] args) {
        Agent agent1 = new Agent("Agent-1");
        Agent agent2 = new Agent("Agent-2");
        Agent agent3 = new Agent("Agent-3");

        // Souscriptions : agent2 et agent3 observent agent1
        agent1.subscribe(agent2);
        agent1.subscribe(agent3);

        // Changement dynamique des stratégies
        ScoringStrategy scoring = new ScoringStrategy();
        HistoryStrategy history = new HistoryStrategy();
        agent2.setStrategy(scoring);
        agent3.setStrategy(history);

        // Ajout de transactions sur agent1 (déclenche les notifications)
        agent1.addTransaction(Transaction.builder()
                .id("T1").montant(5000).type(TransactionType.VENTE).build());
        agent1.addTransaction(Transaction.builder()
                .id("T2").montant(1500).type(TransactionType.ACHAT).build());
        agent1.addTransaction(Transaction.builder()
                .id("T3").montant(8200).type(TransactionType.VENTE).build());

        System.out.println();
        agent1.afficher();
        System.out.println("Transaction max de " + agent1.getNom() + " : " + agent1.getMaxTransaction());
        System.out.println("Solde final (Agent-2 / Scoring) : " + scoring.getSolde());
        System.out.println("Historique (Agent-3 / History)  : " + history.getHistory().size() + " transactions");
    }
}