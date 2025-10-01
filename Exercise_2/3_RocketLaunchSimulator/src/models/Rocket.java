package models;

import patterns.Observer;
import java.util.ArrayList;
import java.util.List;

public class Rocket {
    private String stage = "Pre-Launch";
    private int fuel = 100;
    private int altitude = 0;
    private int speed = 0;
    private boolean checksPassed = false;
    private boolean missionFailed = false;
    private boolean orbitReached = false;
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) {
        observers.add(o);
    }

    private void notifyObservers(String status) {
        for (Observer o : observers) {
            o.update(status);
        }
    }

    public boolean isChecksPassed() {
        return checksPassed;
    }

    public boolean isMissionFailed() {
        return missionFailed;
    }

    public boolean isOrbitReached() {
        return orbitReached;
    }
    
    public boolean isLaunchStarted() {
        return !stage.equals("Pre-Launch");
    }

    public void startChecks() {
        if (checksPassed) {
            notifyObservers("Pre-launch checks already completed.");
            return;
        }
        checksPassed = true;
        log("Pre-launch check passed.");
        notifyObservers("All systems are 'Go' for launch.");
    }

    public void launch() {
        if (!checksPassed) {
            notifyObservers("Launch failed: Pre-checks not completed.");
            return;
        }
        if (orbitReached) {
            notifyObservers("Launch aborted: Mission already completed.");
            return;
        }
        stage = "Stage 1";
        log("Launch initiated.");
        notifyObservers("Launch initiated! Stage: " + stage);
        simulate(10);
    }

    public void fastForward(int seconds) {
        if (seconds <= 0) {
            notifyObservers("Fast forward time must be positive.");
            return;
        }
        if (missionFailed || orbitReached) {
            notifyObservers("Cannot fast forward: Mission ended.");
            return;
        }
        simulate(seconds);
    }

    private void simulate(int seconds) {
        for (int i = 1; i <= seconds; i++) {
            if (fuel <= 0) {
                missionFailed = true;
                notifyObservers("Mission Failed due to insufficient fuel.");
                log("Mission failed: Out of fuel at second " + i);
                return;
            }
            consumeFuel();
            increaseAltitude();
            increaseSpeed();
            notifyTelemetry();
            checkStages();
            if (orbitReached) {
                log("Mission succeeded: Orbit achieved.");
                return;
            }
        }
    }

    private void consumeFuel() {
        fuel -= 2;
        if (fuel < 0) fuel = 0;
    }

    private void increaseAltitude() {
        altitude += 10;
    }

    private void increaseSpeed() {
        speed += 100;
    }

    private void notifyTelemetry() {
        notifyObservers(
            String.format("Stage: %s, Fuel: %d%%, Altitude: %d km, Speed: %d km/h",
                stage, fuel, altitude, speed)
        );
    }

    private void checkStages() {
        if (altitude >= 50 && stage.equals("Stage 1")) {
            stage = "Stage 2";
            notifyObservers("Stage 1 complete. Separating stage. Entering Stage 2.");
            log("Transitioned to Stage 2 at altitude " + altitude);
        }
        if (altitude >= 100) {
            stage = "Orbit";
            orbitReached = true;
            notifyObservers("Orbit achieved! Mission Successful.");
            log("Orbit achieved at altitude " + altitude);
        }
    }

    private void log(String message) {
        System.out.println("[LOG] " + message);
    }
}
