package org.example.user;

import org.example.core.News;
import org.example.observer.Observer;
import java.util.Set;

public class User implements Observer {
    private final String name;
    private NotificationStrategy strategy;
    private final Set<String> interests;

    public User(String name, NotificationStrategy strategy, Set<String> interests) {
        this.name = name;
        this.strategy = strategy;
        this.interests = interests; // обязательная инициализация
    }

    public void setNotificationStrategy(NotificationStrategy newStrategy) {
        this.strategy = newStrategy;
        System.out.println(name + " теперь получает уведомления через: "
                + newStrategy.getClass().getSimpleName());
    }

    @Override
    public void update(News news) {
        if (interests.contains(news.getCategory())) {
            strategy.notifyUser(name,
                    news.getTitle() + " | " + news.getContent());
        }
    }
}
