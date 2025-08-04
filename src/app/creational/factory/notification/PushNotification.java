package app.creational.factory.notification;

public class PushNotification implements Notification {
    @Override
    public void notifyUser(String mesaj) {
        System.out.println("[Push] Trimit mesaj: " + mesaj);
    }
}
