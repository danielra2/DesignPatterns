package app.creational.factory;


import app.creational.factory.notification.EmailNotification;
import app.creational.factory.notification.Notification;

public class EmailNotificationCreator extends NotificationCreator {
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
