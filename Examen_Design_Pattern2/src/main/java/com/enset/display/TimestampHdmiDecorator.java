package com.enset.display;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimestampHdmiDecorator extends HdmiDecorator {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public TimestampHdmiDecorator(HDMI decoratedHdmi) {
        super(decoratedHdmi);
    }

    @Override
    public void view(String data) {
        String stampedData = "[Horodatage : " + LocalDateTime.now().format(FORMATTER) + "]\n" + data;
        super.view(stampedData);
    }
}