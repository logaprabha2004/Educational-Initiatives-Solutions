package com.company.satellite.core;

import com.company.satellite.exceptions.PanelInactiveException;
import com.company.satellite.logger.AppLogger;

public class Satellite {

    private SatelliteState state;

    public Satellite() {
        this.state = new SatelliteState();
        AppLogger.getInstance().info("Satellite initialized.");
    }

    public void rotate(String direction) {
        state.setOrientation(direction);
        AppLogger.getInstance().info("Satellite rotated to " + direction);
    }

    public void activatePanels() {
        state.setPanelsActive(true);
        AppLogger.getInstance().info("Solar panels activated.");
    }

    public void deactivatePanels() {
        state.setPanelsActive(false);
        AppLogger.getInstance().info("Solar panels deactivated.");
    }

    public void collectData() throws PanelInactiveException {
        if (!state.isPanelsActive()) {
            throw new PanelInactiveException();
        }
        state.incrementDataCollected(10);
        AppLogger.getInstance().info("Data collected. Total data: " + state.getDataCollected());
    }

    public void printStatus() {
        System.out.println("\n--- Satellite Status ---");
        System.out.println("Orientation: " + state.getOrientation());
        System.out.println("Solar Panels: " + (state.isPanelsActive() ? "Active" : "Inactive"));
        System.out.println("Data Collected: " + state.getDataCollected());
        System.out.println("------------------------");
    }

    public SatelliteState getState() {
        return state;
    }
}
