package models;

import patterns.Observer;
import java.io.IOException;
import java.util.logging.*;

public class FileLoggerObserver implements Observer {
    private static final Logger logger = Logger.getLogger("MissionLog");

    static {
        try {
            FileHandler fileHandler = new FileHandler("mission.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            System.err.println("Failed to initialize file logger: " + e.getMessage());
        }
    }

    @Override
    public void update(String status) {
        logger.info(status);
    }
}
