package be.kdg.sillysealplatform.common.events;

public interface DomainEventWithCatalog extends DomainEvent {
    EventCatalog eventCatalog();
}
