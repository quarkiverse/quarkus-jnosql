package io.quarkiverse.jnosql.mongodb.it;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import jakarta.data.event.PostInsertEvent;
import jakarta.data.event.PreInsertEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

@ApplicationScoped
public class ContactEvents {

    private final List<String> events = new CopyOnWriteArrayList<>();

    void onPreInsert(@Observes PreInsertEvent<Contact> event) {
        events.add("PreInsert:" + event.entity().getName());
    }

    void onPostInsert(@Observes PostInsertEvent<Contact> event) {
        events.add("PostInsert:" + event.entity().getName());
    }

    public List<String> eventsFor(String name) {
        return events.stream().filter(e -> e.endsWith(":" + name)).toList();
    }
}
