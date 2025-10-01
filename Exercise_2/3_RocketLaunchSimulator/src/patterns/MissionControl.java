package patterns;

import models.Rocket;

public class MissionControl {
    private static MissionControl instance;
    private Rocket rocket;

    private MissionControl() {
        this.rocket = new Rocket();
    }

    public static MissionControl getInstance() {
        if (instance == null) {
            instance = new MissionControl();
        }
        return instance;
    }

    public Rocket getRocket() {
        return rocket;
    }
}
