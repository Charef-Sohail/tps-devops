package com.enset.activation;

public class SoftMax implements ActivationFunction {
    @Override
    public double activate(double s) {
        double exp = Math.exp(s);
        return exp / (1.0 + exp);
    }
}