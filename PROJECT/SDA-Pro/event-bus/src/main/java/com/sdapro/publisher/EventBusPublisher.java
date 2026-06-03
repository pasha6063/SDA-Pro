package com.sdapro.publisher;

import java.util.*;

// PATTERN: Observer + Singleton
// RATIONALE: Singleton = only ONE event bus exists in the system.
// Observer = services subscribe to event types and get notified automatically.
// Publishers don't know who is listening — loose coupling between services.

public class EventBusPublisher {

    // Singleton instance
    private static EventBusPublisher instance;

    // Map of eventType → list of observers subscribed to that type
    private final Map<String, List<EventObserver>> subscribers = new HashMap<>();

    private EventBusPublisher() {
        System.out.println("[PATTERN: Singleton + Observer] EventBusPublisher created");
    }

    // Singleton access point
    public static synchronized EventBusPublisher getInstance() {
        if (instance == null) {
            instance = new EventBusPublisher();
        }
        return instance;
    }

    // Subscribe an observer to an event type
    public void subscribe(String eventType, EventObserver observer) {
        subscribers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(observer);
        System.out.println("[PATTERN: Observer] " + observer.getObserverId() + " subscribed to: " + eventType);
    }

    // Publish event — notifies ALL subscribers of that event type
    public void publish(String eventType, Map<String, Object> eventData) {
        System.out.println("[PATTERN: Observer] Publishing event: " + eventType);
        List<EventObserver> obs = subscribers.getOrDefault(eventType, List.of());
        System.out.println("[PATTERN: Observer] Notifying " + obs.size() + " subscribers");
        for (EventObserver o : obs) {
            o.update(eventType, eventData);  // notify each observer
        }
    }

    // Observer interface
    public interface EventObserver {
        String getObserverId();
        void update(String eventType, Map<String, Object> data);
    }
}
