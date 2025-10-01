package structural.decorator;

public class WhatsAppDecorator extends NotifierDecorator {
    public WhatsAppDecorator(Notifier n) {
        super(n);
    }

    public void send(String message) {
        super.send(message);
        System.out.println("WhatsApp: " + message);
    }
}
