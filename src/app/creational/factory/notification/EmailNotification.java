package app.creational.factory.notification;

public class EmailNotification implements Notification {
    @Override
    public void notifyUser(String mesaj) {
        System.out.println("[Email] Trimit mesaj: "+mesaj);
    }
}
