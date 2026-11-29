package com.enset.container;

import com.enset.aspects.Log;
import com.enset.aspects.SecuredBy;
import com.enset.display.HDMI;
import com.enset.model.Agent;
import com.enset.model.Transaction;

import java.util.HashMap;
import java.util.Map;

public class AgentContainer {
    private static volatile AgentContainer instance;
    private final Map<String, Agent> agents = new HashMap<>();
    private HDMI hdmi;

    private AgentContainer() {
    }

    public static AgentContainer getInstance() {
        if (instance == null) {
            synchronized (AgentContainer.class) {
                if (instance == null) {
                    instance = new AgentContainer();
                }
            }
        }
        return instance;
    }

    @SecuredBy(roles = {"ADMIN"})
    public void addAgent(Agent agent) {
        if (agent == null || agent.getNom() == null) {
            throw new IllegalArgumentException("L'agent et son nom ne peuvent pas être nuls.");
        }
        agents.put(agent.getNom(), agent);
    }

    @SecuredBy(roles = {"ADMIN"})
    public Agent removeAgent(String nom) {
        return agents.remove(nom);
    }

    public Agent findAgent(String nom) {
        return agents.get(nom);
    }

    public Map<String, Agent> getAgents() {
        return agents;
    }

    public void setHdmi(HDMI hdmi) {
        this.hdmi = hdmi;
    }

    @Log
    @SecuredBy(roles = {"ADMIN", "USER"})
    public void displayState() {
        if (hdmi == null) {
            throw new IllegalStateException("Aucun afficheur HDMI n'est branché au conteneur.");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("État du Conteneur d'Agents (Total : ").append(agents.size()).append(")\n");
        for (Agent agent : agents.values()) {
            sb.append("-> Agent : ").append(agent.getNom())
                    .append(" | Nb transactions : ").append(agent.getTransactions().size());
            Transaction max = agent.getMaxTransaction();
            if (max != null) {
                sb.append(" | Max : ").append(max.getMontant()).append(" (").append(max.getType()).append(")");
            }
            sb.append("\n");
        }
        hdmi.view(sb.toString());
    }
}