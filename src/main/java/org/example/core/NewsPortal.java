package org.example.core;

import org.example.observer.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class NewsPortal implements Subject {
    private static volatile NewsPortal instance;
    private final List<Observer> observers = new CopyOnWriteArrayList<>();

    private NewsPortal() {}

    public static NewsPortal getInstance() {
        if (instance == null) {
            synchronized (NewsPortal.class) {
                if (instance == null) {
                    instance = new NewsPortal();
                }
            }
        }
        return instance;
    }

    public void publish(News news) {
        System.out.println("\nСтатья опубликована: " + news.getTitle());
        notifyObservers(news);
    }

    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(News news) {
        for (Observer o : observers) {
            o.update(news);
        }
    }
}
