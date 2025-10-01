package com.company.satellite.commands;

import com.company.satellite.core.Satellite;
import com.company.satellite.exceptions.SatelliteException;

public class RotateCommand implements Command {

    private Satellite satellite;
    private String direction;

    public RotateCommand(Satellite satellite, String direction) {
        this.satellite = satellite;
        this.direction = direction;
    }

    @Override
    public void execute() throws SatelliteException {
        if (!isValidDirection(direction)) {
            throw new SatelliteException("Invalid direction: " + direction + ". Allowed: North, South, East, West.");
        }
        satellite.rotate(direction);
    }

    private boolean isValidDirection(String dir) {
        return dir.equalsIgnoreCase("North") ||
               dir.equalsIgnoreCase("South") ||
               dir.equalsIgnoreCase("East") ||
               dir.equalsIgnoreCase("West");
    }
}
