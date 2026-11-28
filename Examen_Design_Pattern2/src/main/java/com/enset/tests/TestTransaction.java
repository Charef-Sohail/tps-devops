package com.enset.tests;

import com.enset.model.Transaction;
import com.enset.model.TransactionType;

import java.time.LocalDate;

public class TestTransaction {
    public static void main(String[] args) {
        Transaction t1 = Transaction.builder()
                .id("T001")
                .date(LocalDate.of(2026, 11, 28))
                .montant(4500.0)
                .type(TransactionType.VENTE)
                .build();

        Transaction t2 = Transaction.builder()
                .id("T002")
                .montant(1200.5)
                .type(TransactionType.ACHAT)
                .build();

        System.out.println("Transaction 1 : " + t1);
        System.out.println("Transaction 2 : " + t2);

        // Test de validation du Builder
        try {
            Transaction.builder().id("T003").montant(-100).build();
        } catch (Exception e) {
            System.out.println("Validation Builder OK -> " + e.getMessage());
        }
    }
}