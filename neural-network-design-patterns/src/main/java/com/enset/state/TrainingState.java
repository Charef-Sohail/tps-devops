package com.enset.state;

import com.enset.core.NeuralNetwork;

public class TrainingState implements State {
    @Override
    public void train(NeuralNetwork nn) {
        System.out.println("[State] Le réseau est déjà en cours d'entraînement.");
    }

    @Override
    public void fit(NeuralNetwork nn) {
        throw new IllegalStateException("Action fit() impossible pendant l'entraînement.");
    }

    @Override
    public double[] predict(NeuralNetwork nn, double[] input) {
        throw new IllegalStateException("Impossible de prédire : le réseau est en cours d'entraînement (TRAINING).");
    }

    @Override
    public String getName() {
        return "TRAINING";
    }
}