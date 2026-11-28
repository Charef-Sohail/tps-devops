package com.enset.tests;

import com.enset.container.AgentContainer;
import com.enset.display.EcranHDMI;
import com.enset.display.HdmiVgaAdapter;
import com.enset.display.ProjecteurVGA;
import com.enset.model.Agent;
import com.enset.model.Transaction;
import com.enset.model.TransactionType;

public class TestContainer {
    public static void main(String[] args) {
        // 1. Vérification du Singleton
        AgentContainer c1 = AgentContainer.getInstance();
        AgentContainer c2 = AgentContainer.getInstance();
        System.out.println("Même instance Singleton ? " + (c1 == c2));

        // 2. Ajout d'agents et de transactions
        Agent a1 = new Agent("Alpha");
        a1.addTransaction(Transaction.builder().id("T1").montant(3500).type(TransactionType.VENTE).build());
        a1.addTransaction(Transaction.builder().id("T2").montant(7200).type(TransactionType.ACHAT).build());

        Agent a2 = new Agent("Beta");
        a2.addTransaction(Transaction.builder().id("T3").montant(1800).type(TransactionType.VENTE).build());

        c1.addAgent(a1);
        c1.addAgent(a2);

        // 3. Recherche d'un agent
        System.out.println("Recherche 'Alpha' : " + (c1.findAgent("Alpha") != null ? "Trouvé" : "Absent"));

        // 4. Affichage via un écran HDMI natif
        c1.setHdmi(new EcranHDMI());
        c1.displayState();

        // 5. Suppression d'un agent puis affichage via un projecteur VGA (Adapter)
        c1.removeAgent("Beta");
        c1.setHdmi(new HdmiVgaAdapter(new ProjecteurVGA()));
        c1.displayState();
    }
}