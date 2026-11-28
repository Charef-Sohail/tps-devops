package com.enset.display;

public class HdmiVgaAdapter implements HDMI {
    private final VGA vga;

    public HdmiVgaAdapter(VGA vga) {
        this.vga = vga;
    }

    @Override
    public void view(String data) {
        System.out.println("[Adapter HDMI -> VGA] Conversion du signal vidéo...");
        vga.print(data);
    }
}