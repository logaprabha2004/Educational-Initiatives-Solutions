package behavioral.observer;

public class TvDisplay implements Observer {
    public void update(int temperature) {
        System.out.println("TV Display: Temp = " + temperature + "°C");
    }
}
