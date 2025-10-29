package org.example.observer;

import org.example.core.News;

public interface Observer {
    void update(News news);
}
