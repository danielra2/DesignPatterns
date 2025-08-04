package app.creational.factory;


import app.creational.factory.notification.Notification;

public abstract class NotificationCreator {

    protected abstract Notification createNotification();
    public void trimite(String mesaj) {
        Notification n=createNotification();
        n.notifyUser(mesaj);
    }
}