package com.enset.observer;

import com.enset.core.NeuralNetwork;

public class Dashboard implements Observer {
    @Override
    public void update(NeuralNetwork nn) {
        System.out.println("[Dashboard] État du réseau mis à jour -> "
                + nn.getStateName()
                + " | Nombre de couches : " + nn.getLayers().size());
    }
}