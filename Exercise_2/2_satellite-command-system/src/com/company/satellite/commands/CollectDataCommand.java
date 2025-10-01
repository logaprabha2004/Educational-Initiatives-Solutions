package com.company.satellite.commands;

import com.company.satellite.core.Satellite;
import com.company.satellite.exceptions.PanelInactiveException;
import com.company.satellite.exceptions.SatelliteException;

public class CollectDataCommand implements Command {

    private Satellite satellite;

    public CollectDataCommand(Satellite satellite) {
        this.satellite = satellite;
    }

    @Override
    public void execute() throws SatelliteException {
        try {
            satellite.collectData();
        } catch (PanelInactiveException e) {
            throw e; // Re-throw to be handled centrally
        }
    }
}
