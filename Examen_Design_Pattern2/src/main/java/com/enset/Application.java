package com.enset;

import com.enset.aspects.SecurityContext;
import com.enset.container.AgentContainer;
import com.enset.display.EcranHDMI;
import com.enset.display.HdmiVgaAdapter;
import com.enset.display.ProjecteurVGA;
import com.enset.display.TimestampHdmiDecorator;
import com.enset.model.Agent;
import com.enset.model.Transaction;
import com.enset.model.TransactionType;
import com.enset.strategy.HistoryStrategy;
import com.enset.strategy.ScoringStrategy;

public class Application {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("1. BUILDER, OBSERVER, STRATEGY, @Log & @Cachable");
        System.out.println("====================================================");

        Agent agent1 = new Agent("Agent-A");
        Agent agent2 = new Agent("Agent-B");
        Agent agent3 = new Agent("Agent-C");

        ScoringStrategy scoring = new ScoringStrategy();
        HistoryStrategy history = new HistoryStrategy();
        agent2.setStrategy(scoring);
        agent3.setStrategy(history);

        agent1.subscribe(agent2);
        agent1.subscribe(agent3);

        agent1.addTransaction(Transaction.builder().id("T1").montant(4000).type(TransactionType.VENTE).build());
        agent1.addTransaction(Transaction.builder().id("T2").montant(1500).type(TransactionType.ACHAT).build());

        // Test @Cachable : MISS puis HIT puis invalidation
        System.out.println("Max (appel 1) : " + agent1.getMaxTransaction());
        System.out.println("Max (appel 2) : " + agent1.getMaxTransaction());
        agent1.addTransaction(Transaction.builder().id("T3").montant(9500).type(TransactionType.VENTE).build());
        System.out.println("Max (appel 3) : " + agent1.getMaxTransaction());

        System.out.println("Solde Scoring (Agent-B) : " + scoring.getSolde());
        System.out.println("Historique (Agent-C)    : " + history.getHistory().size() + " transactions");

        System.out.println("\n====================================================");
        System.out.println("2. TEST @SecuredBy : ACCÈS REFUSÉS (NON CONNECTÉ / USER)");
        System.out.println("====================================================");

        AgentContainer container = AgentContainer.getInstance();

        try {
            container.addAgent(agent1);
        } catch (SecurityException e) {
            System.out.println("Exception attendue : " + e.getMessage());
        }

        SecurityContext.authenticate("user", "0000", "USER");
        try {
            container.addAgent(agent1);
        } catch (SecurityException e) {
            System.out.println("Exception attendue : " + e.getMessage());
        }

        System.out.println("\n====================================================");
        System.out.println("3. AUTHENTIFICATION ADMIN + SINGLETON + ADAPTER + DECORATOR + PROTOTYPE");
        System.out.println("====================================================");

        SecurityContext.authenticate("admin", "1234", "ADMIN", "USER");
        container.addAgent(agent1);
        container.addAgent(agent2);

        // Pattern Prototype (Q5)
        Agent cloneA = agent1.clone();
        container.addAgent(cloneA);

        // Affichage natif HDMI
        container.setHdmi(new EcranHDMI());
        container.displayState();

        // Affichage VGA via Adapter + Decorator d'horodatage (Q4 + Q5)
        container.removeAgent("Agent-B");
        container.setHdmi(new TimestampHdmiDecorator(new HdmiVgaAdapter(new ProjecteurVGA())));
        container.displayState();
    }
}