package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private List<Observer> observers = new ArrayList<>();
    private int temperature;

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        for (Observer o : observers) {
            o.update(temperature);
        }
    }
}
