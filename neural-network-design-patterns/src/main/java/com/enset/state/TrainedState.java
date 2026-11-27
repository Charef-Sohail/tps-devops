package com.enset.state;

import com.enset.core.NeuralNetwork;

public class TrainedState implements State {

    @Override
    public void train(NeuralNetwork nn) {
        System.out.println("[State] Le réseau est déjà entraîné.");
    }

    @Override
    public void fit(NeuralNetwork nn) {
        System.out.println("[State] Le réseau est déjà prêt pour l'exécution.");
    }

    @Override
    public double[] predict(NeuralNetwork nn, double[] input) {
        return nn.executePredict(input);
    }

    @Override
    public String getName() {
        return "TRAINED";
    }
}