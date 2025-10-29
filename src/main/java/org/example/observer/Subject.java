package org.example.observer;

import org.example.core.News;

public interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(News news);
}
