package com.enset.builder;

import com.enset.activation.ActivationFunction;
import com.enset.activation.Sigmoid;
import com.enset.core.*;
import com.enset.decorator.DropoutLayerDecorator;
import com.enset.decorator.NormalizationLayerDecorator;
import com.enset.observer.Observer;

import java.util.List;
import java.util.Random;

public class NeuralNetworkBuilder {
    private final NeuralNetwork nn = new NeuralNetwork();
    private final Random random = new Random();
    private ActivationFunction defaultActivation = new Sigmoid();
    private double defaultBias = 0.1;

    public NeuralNetworkBuilder withDefaultActivation(ActivationFunction activation) {
        this.defaultActivation = activation;
        return this;
    }

    public NeuralNetworkBuilder withDefaultBias(double bias) {
        this.defaultBias = bias;
        return this;
    }

    public NeuralNetworkBuilder addInputLayer(int neuronCount) {
        InputLayer layer = new InputLayer();
        populateNeurons(layer, neuronCount, null);
        nn.addLayer(layer);
        return this;
    }

    public NeuralNetworkBuilder addHiddenLayer(int neuronCount, boolean normalize, double dropoutRate) {
        Layer layer = new HiddenLayer();
        populateNeurons(layer, neuronCount, defaultActivation);

        if (normalize) {
            layer = new NormalizationLayerDecorator(layer);
        }
        if (dropoutRate > 0.0) {
            layer = new DropoutLayerDecorator(layer, dropoutRate);
        }
        nn.addLayer(layer);
        return this;
    }

    public NeuralNetworkBuilder addOutputLayer(int neuronCount, ActivationFunction activation) {
        OutputLayer layer = new OutputLayer();
        populateNeurons(layer, neuronCount, activation != null ? activation : defaultActivation);
        nn.addLayer(layer);
        return this;
    }

    public NeuralNetworkBuilder addObserver(Observer observer) {
        nn.subscribe(observer);
        return this;
    }

    public NeuralNetwork build() {
        List<Layer> layers = nn.getLayers();
        // Connexion complète (fully connected) entre chaque couche i et i+1
        for (int i = 0; i < layers.size() - 1; i++) {
            List<Neuron> currentNeurons = layers.get(i).getNeurons();
            List<Neuron> nextNeurons = layers.get(i + 1).getNeurons();
            for (Neuron src : currentNeurons) {
                for (Neuron dest : nextNeurons) {
                    double weight = Math.round(random.nextDouble() * 100.0) / 100.0; // W dans [0, 1]
                    Connection connection = new Connection(weight, src, dest);
                    src.addOutputConnection(connection);
                    dest.addInputConnection(connection);
                }
            }
        }
        return nn;
    }

    private void populateNeurons(Layer layer, int count, ActivationFunction activation) {
        for (int i = 0; i < count; i++) {
            Neuron n = new Neuron(defaultBias);
            if (activation != null) {
                n.setActivationFunction(activation);
            }
            layer.addNeuron(n);
        }
    }
}