package com.enset.display;

public class EcranHDMI implements HDMI {
    @Override
    public void view(String data) {
        System.out.println("========== ÉCRAN HDMI ==========");
        System.out.println(data);
        System.out.println("================================");
    }
}