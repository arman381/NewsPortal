package org.example.core;

import org.example.user.*;
import java.util.Set;

public class PortalFactory {

    public User createUser(String name,
                           NotificationStrategy strategy,
                           Set<String> interests) {
        return new User(name, strategy, interests);
    }
}
