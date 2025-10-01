package patterns;

import models.Rocket;

public class LaunchCommands {

    public static class StartChecks implements Command {
        private Rocket rocket;

        public StartChecks(Rocket rocket) {
            this.rocket = rocket;
        }

        @Override
        public void execute() throws CommandExecutionException {
            if (rocket.isChecksPassed()) {
                throw new CommandExecutionException("Pre-launch checks already completed.");
            }
            rocket.startChecks();
        }
    }

    public static class Launch implements Command {
        private Rocket rocket;

        public Launch(Rocket rocket) {
            this.rocket = rocket;
        }

        @Override
        public void execute() throws CommandExecutionException {
            if (!rocket.isChecksPassed()) {
                throw new CommandExecutionException("Cannot launch: Pre-launch checks not completed.");
            }
            if (rocket.isMissionFailed() || rocket.isOrbitReached()) {
                throw new CommandExecutionException("Mission already ended.");
            }
            rocket.launch();
        }
    }

    public static class FastForward implements Command {
        private Rocket rocket;
        private int seconds;

        public FastForward(Rocket rocket, int seconds) {
            this.rocket = rocket;
            this.seconds = seconds;
        }

        @Override
        public void execute() throws CommandExecutionException {
            if (seconds <= 0) {
                throw new CommandExecutionException("Fast forward seconds must be positive.");
            }
            if (rocket.isMissionFailed() || rocket.isOrbitReached()) {
                throw new CommandExecutionException("Mission already ended.");
            }
            if (!rocket.isLaunchStarted()) {
                throw new CommandExecutionException("Launch not started. Cannot fast forward.");
            }
            rocket.fastForward(seconds);
        }
    }
}
