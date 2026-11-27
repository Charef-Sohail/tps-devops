package com.enset.state;

import com.enset.core.NeuralNetwork;

public interface State {
    void train(NeuralNetwork nn);
    void fit(NeuralNetwork nn);
    double[] predict(NeuralNetwork nn, double[] input);
    String getName();
}
