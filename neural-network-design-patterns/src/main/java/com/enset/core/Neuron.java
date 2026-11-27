package com.enset.core;

import com.enset.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.List;

public class Neuron {
    private double bias;
    private double outputValue;
    private ActivationFunction activationFunction;
    private final List<Connection> inputs = new ArrayList<>();
    private final List<Connection> outputs = new ArrayList<>();

    public Neuron() {
        this(0.0);
    }

    public Neuron(double bias) {
        this.bias = bias;
    }

    public double calculate() {
        double sum = this.bias;
        for (Connection c : inputs) {
            sum += c.getSource().getOutputValue() * c.getWeight();
        }
        this.outputValue = (activationFunction != null) ? activationFunction.activate(sum) : sum;
        return this.outputValue;
    }

    public void addInputConnection(Connection c) { inputs.add(c); }
    public void addOutputConnection(Connection c) { outputs.add(c); }

    public double getBias() { return bias; }
    public void setBias(double bias) { this.bias = bias; }
    public double getOutputValue() { return outputValue; }
    public void setOutputValue(double outputValue) { this.outputValue = outputValue; }
    public ActivationFunction getActivationFunction() { return activationFunction; }
    public void setActivationFunction(ActivationFunction activationFunction) {
        this.activationFunction = activationFunction;
    }
    public List<Connection> getInputs() { return inputs; }
    public List<Connection> getOutputs() { return outputs; }
}