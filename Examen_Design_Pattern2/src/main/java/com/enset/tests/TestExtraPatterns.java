package com.enset.tests;

import com.enset.container.AgentContainer;
import com.enset.display.HdmiVgaAdapter;
import com.enset.display.ProjecteurVGA;
import com.enset.display.TimestampHdmiDecorator;
import com.enset.model.Agent;
import com.enset.model.Transaction;
import com.enset.model.TransactionType;

public class TestExtraPatterns {
    public static void main(String[] args) {
        AgentContainer container = AgentContainer.getInstance();

        Agent original = new Agent("Agent-Original");
        original.addTransaction(Transaction.builder()
                .id("T10").montant(2500).type(TransactionType.VENTE).build());

        // 1. Test Prototype : clonage indépendant
        Agent clone = original.clone();
        clone.addTransaction(Transaction.builder()
                .id("T11").montant(9000).type(TransactionType.VENTE).build());

        container.addAgent(original);
        container.addAgent(clone);

        // 2. Test Decorator combiné avec Adapter (Horodatage + VGA via HDMI)
        container.setHdmi(new TimestampHdmiDecorator(new HdmiVgaAdapter(new ProjecteurVGA())));
        container.displayState();
    }
}