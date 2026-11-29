package com.enset.display;

public abstract class HdmiDecorator implements HDMI {
    protected final HDMI decoratedHdmi;

    public HdmiDecorator(HDMI decoratedHdmi) {
        this.decoratedHdmi = decoratedHdmi;
    }

    @Override
    public void view(String data) {
        decoratedHdmi.view(data);
    }
}