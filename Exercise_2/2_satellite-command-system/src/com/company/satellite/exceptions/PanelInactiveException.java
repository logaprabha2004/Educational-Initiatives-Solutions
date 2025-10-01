package com.company.satellite.exceptions;

public class PanelInactiveException extends SatelliteException {
    public PanelInactiveException() {
        super("Cannot collect data: Solar panels are not active.");
    }
}
