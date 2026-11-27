package com.enset.decorator;

import com.enset.core.Layer;
import com.enset.core.Neuron;
import java.util.Random;

public class DropoutLayerDecorator extends LayerDecorator {
    private final double rate;
    private final Random random = new Random();

    public DropoutLayerDecorator(Layer decoratedLayer, double rate) {
        super(decoratedLayer);
        if (rate < 0.0 || rate >= 1.0) {
            throw new IllegalArgumentException("Le taux de dropout doit être dans [0, 1[.");
        }
        this.rate = rate;
    }

    @Override
    public void process() {
        super.process();
        int dropped = 0;
        for (Neuron n : decoratedLayer.getNeurons()) {
            if (random.nextDouble() < rate) {
                n.setOutputValue(0.0);
                dropped++;
            }
        }
        System.out.println("[Decorator] Dropout (" + (int) (rate * 100) + "%) appliqué : " + dropped + " neurone(s) désactivé(s).");
    }
}