package com.company.satellite.commands;

import com.company.satellite.exceptions.SatelliteException;

public interface Command {
    void execute() throws SatelliteException;
}
