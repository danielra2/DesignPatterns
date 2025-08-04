package app.creational.factory;


import app.creational.factory.notification.Notification;
import app.creational.factory.notification.PushNotification;

public class PushNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new PushNotification();
    }
}
