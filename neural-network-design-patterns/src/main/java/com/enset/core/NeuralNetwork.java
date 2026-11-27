package com.enset.core;

import com.enset.observer.Observable;
import com.enset.observer.Observer;
import com.enset.state.ConstructionState;
import com.enset.state.State;

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork implements Observable, Cloneable {
    private State state;
    private final List<Layer> layers = new ArrayList<>();
    private final List<Observer> observers = new ArrayList<>();

    public NeuralNetwork() {
        this.state = new ConstructionState();
    }

    public void addLayer(Layer layer) {
        layers.add(layer);
    }

    public List<Layer> getLayers() {
        return layers;
    }

    public void setState(State state) {
        this.state = state;
        notifyObservers();
    }

    public String getStateName() {
        return state.getName();
    }

    // --- Délégation au Pattern State ---

    public void train() {
        state.train(this);
    }

    public void fit() {
        state.fit(this);
    }

    public double[] predict(double[] input) {
        return state.predict(this, input);
    }

    // Propagation avant (Forward Propagation) appelée uniquement depuis TrainedState
    public double[] executePredict(double[] input) {
        if (layers.isEmpty()) {
            throw new IllegalStateException("Le réseau ne contient aucune couche.");
        }
        Layer inputLayer = layers.get(0);
        List<Neuron> inputNeurons = inputLayer.getNeurons();
        if (input.length != inputNeurons.size()) {
            throw new IllegalArgumentException("La taille du vecteur d'entrée" +
                    " ne correspond pas à la couche d'entrée.");
        }
        // 1. Injection des entrées X_i
        for (int i = 0; i < input.length; i++) {
            inputNeurons.get(i).setOutputValue(input[i]);
        }
        // 2. Traitement couche par couche (déclenche les décorateurs éventuels)
        for (Layer layer : layers) {
            layer.process();
        }
        // 3. Extraction du vecteur de sortie Y
        Layer outputLayer = layers.get(layers.size() - 1);
        List<Neuron> outputNeurons = outputLayer.getNeurons();
        double[] outputs = new double[outputNeurons.size()];
        for (int i = 0; i < outputNeurons.size(); i++) {
            outputs[i] = outputNeurons.get(i).getOutputValue();
        }
        return outputs;
    }

    // --- Implémentation du Pattern Observer ---

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }



    @Override
    public NeuralNetwork clone() {
        NeuralNetwork copy = new NeuralNetwork();
        java.util.Map<Neuron, Neuron> neuronMap = new java.util.HashMap<>();

        // 1. Cloner les couches et leurs neurones
        for (Layer layer : this.layers) {
            Layer clonedLayer;
            if (layer instanceof InputLayer) {
                clonedLayer = new InputLayer();
            } else if (layer instanceof OutputLayer) {
                clonedLayer = new OutputLayer();
            } else {
                clonedLayer = new HiddenLayer();
            }

            for (Neuron original : layer.getNeurons()) {
                Neuron clonedNeuron = new Neuron(original.getBias());
                clonedNeuron.setActivationFunction(original.getActivationFunction());
                clonedNeuron.setOutputValue(original.getOutputValue());
                clonedLayer.addNeuron(clonedNeuron);
                neuronMap.put(original, clonedNeuron);
            }
            copy.addLayer(clonedLayer);
        }

        // 2. Recréer les connexions avec les mêmes poids W
        for (Layer layer : this.layers) {
            for (Neuron original : layer.getNeurons()) {
                for (Connection c : original.getOutputs()) {
                    Neuron clonedSrc = neuronMap.get(c.getSource());
                    Neuron clonedDest = neuronMap.get(c.getDestination());
                    Connection clonedConn = new Connection(c.getWeight(),
                            clonedSrc, clonedDest);
                    clonedSrc.addOutputConnection(clonedConn);
                    clonedDest.addInputConnection(clonedConn);
                }
            }
        }
        return copy;
    }
}