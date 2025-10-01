package structural.decorator;

public abstract class NotifierDecorator implements Notifier {
    protected Notifier wrapped;

    public NotifierDecorator(Notifier n) {
        this.wrapped = n;
    }

    public void send(String message) {
        wrapped.send(message);
    }
}
