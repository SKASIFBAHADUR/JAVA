package design_pattrens.factory;

public class main {
    public static void main(String[] args) {
        String message = "hii";
        Notifier notifier = NOtifierFactory.getNotifier("Email");
        notifier.send(message);
    }
}
