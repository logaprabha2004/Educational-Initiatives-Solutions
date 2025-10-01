package patterns;

public class TelemetrySystem implements Observer {
    @Override
    public void update(String status) {
        System.out.println("[TELEMETRY] " + status);
    }
}
