package com.company.satellite.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AppLogger {

    private static final AppLogger instance = new AppLogger();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private AppLogger() {}

    public static AppLogger getInstance() {
        return instance;
    }

    public void info(String message) {
        System.out.println(formatMessage("INFO", message));
    }

    public void error(String message) {
        System.err.println(formatMessage("ERROR", message));
    }

    public void warn(String message) {
        System.out.println(formatMessage("WARN", message));
    }

    private String formatMessage(String level, String message) {
        return String.format("[%s] %s: %s", level, LocalDateTime.now().format(formatter), message);
    }
}
