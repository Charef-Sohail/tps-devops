package com.enset.model;

import com.enset.aspects.Cachable;
import com.enset.aspects.Log;
import com.enset.observer.Event;
import com.enset.observer.Observable;
import com.enset.observer.Observer;
import com.enset.strategy.DefaultStrategy;
import com.enset.strategy.NotificationStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Agent implements Observable, Observer, Cloneable {
    private final String nom;
    private final List<Transaction> transactions = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();
    private NotificationStrategy strategy = new DefaultStrategy();

    public Agent(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public NotificationStrategy getStrategy() {
        return strategy;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        notifyObservers(new Event(this.nom, transaction));
    }

    public void afficher() {
        System.out.println("=== Agent : " + nom + " ===");
        if (transactions.isEmpty()) {
            System.out.println("  Aucune transaction.");
        } else {
            for (Transaction t : transactions) {
                System.out.println("  - " + t);
            }
        }
    }

    @Log
    @Cachable
    public Transaction getMaxTransaction() {
        return transactions.stream()
                .max(Comparator.comparingDouble(Transaction::getMontant))
                .orElse(null);
    }

    @Override
    public void subscribe(Observer observer) {
        if (observer != this && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Event event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }

    @Override
    public void update(Event event) {
        System.out.print("Agent '" + nom + "' -> ");
        strategy.handleNotification(event);
    }

    @Override
    public Agent clone() {
        Agent copy = new Agent(this.nom + "_Clone");
        copy.transactions.addAll(this.transactions);
        copy.setStrategy(this.strategy);
        return copy;
    }
}