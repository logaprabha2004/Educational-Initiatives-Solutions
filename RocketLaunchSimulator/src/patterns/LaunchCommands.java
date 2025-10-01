package patterns;

import models.Rocket;

public class LaunchCommands {
    public static class StartChecks implements Command {
        private Rocket rocket;
        public StartChecks(Rocket r) { this.rocket = r; }
        public void execute() { rocket.startChecks(); }
    }

    public static class Launch implements Command {
        private Rocket rocket;
        public Launch(Rocket r) { this.rocket = r; }
        public void execute() { rocket.launch(); }
    }

    public static class FastForward implements Command {
        private Rocket rocket; private int seconds;
        public FastForward(Rocket r, int seconds) { this.rocket = r; this.seconds = seconds; }
        public void execute() { rocket.fastForward(seconds); }
    }

    public static class Status implements Command {
        private Rocket rocket;
        public Status(Rocket r) { this.rocket = r; }
        public void execute() { rocket.printStatus(); }
    }

    public static class Abort implements Command {
        private Rocket rocket;
        public Abort(Rocket r) { this.rocket = r; }
        public void execute() { rocket.abortMission(); }
    }

    public static class EmergencyShutdown implements Command {
        private Rocket rocket;
        public EmergencyShutdown(Rocket r) { this.rocket = r; }
        public void execute() { rocket.emergencyShutdown(); }
    }
}
