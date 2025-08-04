package app;


import app.creational.factory.EmailNotificationCreator;
import app.creational.factory.NotificationCreator;
import app.creational.factory.PushNotificationCreator;
import app.creational.factory.SmsNotificationCreator;
import app.creational.superBuilder.Masina;

import java.util.List;

public class Main {
    public static void main(String[] args) {

//        Masina masina =
//        Masina.Builder().model("testla")
//                .marca("Test").builder();
//
//
//        masina.display();

//        Masina masina = Masina.builder().marca("test").build();

        NotificationCreator creator;

        creator=new EmailNotificationCreator();
        creator.trimite("Este un email!");

        creator=new PushNotificationCreator();
        creator.trimite("Este un push notification!");

        creator=new SmsNotificationCreator();
        creator.trimite("Este un sms");


    }
}