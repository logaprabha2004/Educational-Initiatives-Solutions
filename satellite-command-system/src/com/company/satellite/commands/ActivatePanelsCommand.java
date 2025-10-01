package com.company.satellite.commands;

import com.company.satellite.core.Satellite;

public class ActivatePanelsCommand implements Command {

    private Satellite satellite;

    public ActivatePanelsCommand(Satellite satellite) {
        this.satellite = satellite;
    }

    @Override
    public void execute() {
        satellite.activatePanels();
    }
}
