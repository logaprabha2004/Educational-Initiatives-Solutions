package com.company.satellite.core;

public class SatelliteState {

    private String orientation;
    private boolean panelsActive;
    private int dataCollected;

    public SatelliteState() {
        orientation = "North"; // Default initial state
        panelsActive = false;
        dataCollected = 0;
    }

    public String getOrientation() {
        return orientation;
    }

    public void setOrientation(String direction) {
        // Additional validation can be added here
        this.orientation = direction;
    }

    public boolean isPanelsActive() {
        return panelsActive;
    }

    public void setPanelsActive(boolean status) {
        this.panelsActive = status;
    }

    public int getDataCollected() {
        return dataCollected;
    }

    public void incrementDataCollected(int amount) {
        this.dataCollected += amount;
    }
}
