package com.enset.model;

import java.time.LocalDate;

public class Transaction {
    private final String id;
    private final LocalDate date;
    private final double montant;
    private final TransactionType type;

    private Transaction(TransactionBuilder builder) {
        this.id = builder.id;
        this.date = builder.date;
        this.montant = builder.montant;
        this.type = builder.type;
    }

    public static TransactionBuilder builder() {
        return new TransactionBuilder();
    }

    public String getId() { return id; }
    public LocalDate getDate() { return date; }
    public double getMontant() { return montant; }
    public TransactionType getType() { return type; }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", date=" + date +
                ", montant=" + montant +
                ", type=" + type +
                '}';
    }

    public static class TransactionBuilder {
        private String id;
        private LocalDate date = LocalDate.now();
        private double montant;
        private TransactionType type;

        public TransactionBuilder id(String id) {
            this.id = id;
            return this;
        }

        public TransactionBuilder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public TransactionBuilder montant(double montant) {
            if (montant < 0) {
                throw new IllegalArgumentException("Le montant doit être positif.");
            }
            this.montant = montant;
            return this;
        }

        public TransactionBuilder type(TransactionType type) {
            this.type = type;
            return this;
        }

        public Transaction build() {
            if (id == null || id.isBlank()) {
                throw new IllegalStateException("L'identifiant de la transaction est obligatoire.");
            }
            if (type == null) {
                throw new IllegalStateException("Le type de transaction (VENTE/ACHAT) est obligatoire.");
            }
            return new Transaction(this);
        }
    }
}