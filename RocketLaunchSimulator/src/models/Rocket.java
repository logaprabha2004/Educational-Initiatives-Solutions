package models;

import patterns.Observer;
import java.util.*;

public class Rocket {
    private String stage = "Pre-Launch";
    private int fuel = 100;
    private int altitude = 0;
    private int speed = 0;
    private boolean checksPassed = false;
    private boolean missionActive = false;
    private boolean aborted = false;

    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) { observers.add(o); }

    private void notifyObservers(String status) {
        for (Observer o : observers) o.update(status);
    }

    public void startChecks() {
        if (checksPassed) {
            notifyObservers("Checks already completed.");
            return;
        }
        checksPassed = true;
        notifyObservers("All systems are 'Go' for launch.");
    }

    public void launch() {
        if (!checksPassed) {
            notifyObservers("Launch failed: Pre-checks not completed.");
            return;
        }
        if (missionActive) {
            notifyObservers("Launch already in progress.");
            return;
        }
        missionActive = true;
        stage = "Stage 1";
        notifyObservers("Launch initiated! Stage: " + stage);
        simulate(10);
    }

    public void fastForward(int seconds) {
        if (seconds <= 0) {
            notifyObservers("Invalid time: must be positive.");
            return;
        }
        simulate(seconds);
    }

    private void simulate(int seconds) {
        if (!missionActive || aborted) return;

        for (int i = 1; i <= seconds; i++) {
            if (fuel <= 0) {
                notifyObservers("Mission Failed: Out of fuel.");
                missionActive = false;
                return;
            }
            fuel -= 2;
            altitude += 10;
            speed += 100;
            notifyObservers("Stage: " + stage + ", Fuel: " + fuel + "%, Altitude: " 
                            + altitude + " km, Speed: " + speed + " km/h");

            if (altitude >= 50 && stage.equals("Stage 1")) {
                stage = "Stage 2";
                notifyObservers("Stage 1 complete. Separating stage. Entering Stage 2.");
            }
            if (altitude >= 100) {
                stage = "Orbit";
                notifyObservers("Orbit achieved! Mission Successful.");
                missionActive = false;
                return;
            }
        }
    }

    public void printStatus() {
        notifyObservers("STATUS → Stage: " + stage + ", Fuel: " + fuel + "%, Altitude: " 
                        + altitude + " km, Speed: " + speed + " km/h");
    }

    public void abortMission() {
        if (!missionActive) {
            notifyObservers("No active mission to abort.");
            return;
        }
        aborted = true;
        missionActive = false;
        notifyObservers("Mission aborted! Rocket shut down safely.");
    }

    public void emergencyShutdown() {
        fuel = 0;
        missionActive = false;
        notifyObservers("Emergency shutdown activated! Fuel cut off.");
    }
}
