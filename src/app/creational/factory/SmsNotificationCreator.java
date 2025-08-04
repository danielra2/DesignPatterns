package app.creational.factory;


import app.creational.factory.notification.Notification;
import app.creational.factory.notification.SmsNotification;

public class SmsNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
