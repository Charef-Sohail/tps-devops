package com.enset.decorator;

import com.enset.core.Layer;
import com.enset.core.Neuron;
import java.util.List;

public abstract class LayerDecorator extends Layer {
    protected final Layer decoratedLayer;

    public LayerDecorator(Layer decoratedLayer) {
        this.decoratedLayer = decoratedLayer;
    }

    @Override
    public void addNeuron(Neuron neuron) {
        decoratedLayer.addNeuron(neuron);
    }

    @Override
    public List<Neuron> getNeurons() {
        return decoratedLayer.getNeurons();
    }

    @Override
    public void process() {
        decoratedLayer.process();
    }
}