package com.enset.state;

import com.enset.core.NeuralNetwork;

public class ConstructionState implements State {

    @Override
    public void train(NeuralNetwork nn) {
        System.out.println("[State] Passage de CONSTRUCTION à TRAINING...");
        nn.setState(new TrainingState());

        System.out.println("[State] Entraînement du réseau en cours...");

        System.out.println("[State] Entraînement terminé. Passage à TRAINED.");
        nn.setState(new TrainedState());
    }

    @Override
    public void fit(NeuralNetwork nn) {
        System.out.println("[State] Appel de fit() : passage direct à l'état d'exécution (TRAINED).");
        nn.setState(new TrainedState());
    }

    @Override
    public double[] predict(NeuralNetwork nn, double[] input) {
        throw new IllegalStateException("Impossible de prédire : le réseau est encore en état CONSTRUCTION.");
    }

    @Override
    public String getName() {
        return "CONSTRUCTION";
    }
}