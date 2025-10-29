package org.example;

import org.example.core.*;
import org.example.user.*;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        NewsPortal portal = NewsPortal.getInstance();

        User anna = new User("Анна",
                new EmailNotification(),
                Set.of("Технологии", "Финансы"));

        User ivan = new User("Иван",
                new SmsNotification(),
                Set.of("Спорт"));

        User lina = new User("Лина",
                new PushNotification(),
                Set.of("Технологии"));

        portal.addObserver(anna);
        portal.addObserver(ivan);
        portal.addObserver(lina);

        portal.publish(new News("ИИ меняет мир",
                "Прорыв в технологиях", "Технологии"));

        portal.publish(new News("Финальный матч",
                "Сборная выиграла турнир", "Спорт"));

        anna.setNotificationStrategy(new PushNotification());

        portal.publish(new News("Падение рынка",
                "Акции упали на 5%", "Финансы"));
    }
}
