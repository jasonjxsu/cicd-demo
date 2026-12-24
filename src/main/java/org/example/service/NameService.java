package org.example.service;

import java.util.List;

public class NameService {
    public final List<String> names = List.of("jason", "karman", "syson");

    public String getName(int index) {
        return names.get(index);
    }

    public String getLastName() {
        return names.getLast();
    }

    public String getManName() {
        return names.getFirst();
    }
}
