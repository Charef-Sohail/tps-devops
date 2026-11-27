package com.enset.decorator;

import com.enset.core.Layer;
import com.enset.core.Neuron;

public class NormalizationLayerDecorator extends LayerDecorator {

    public NormalizationLayerDecorator(Layer decoratedLayer) {
        super(decoratedLayer);
    }

    @Override
    public void process() {
        super.process();
        double max = decoratedLayer.getNeurons().stream()
                .mapToDouble(n -> Math.abs(n.getOutputValue()))
                .max()
                .orElse(1.0);

        if (max > 0.0) {
            for (Neuron n : decoratedLayer.getNeurons()) {
                n.setOutputValue(n.getOutputValue() / max);
            }
        }
        System.out.println("[Decorator] Normalisation appliquée sur la couche (" + decoratedLayer.getNeurons().size() + " neurones).");
    }
}