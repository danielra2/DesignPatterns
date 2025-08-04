package app.creational.factory.notification;

public class SmsNotification implements Notification {
    @Override
    public void notifyUser(String mesaj) {
        System.out.println("[SMS] Trimit mesaj: " + mesaj);
    }
}
