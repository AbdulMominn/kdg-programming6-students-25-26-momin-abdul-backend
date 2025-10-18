package be.kdg.prog6.project.common.events;

import java.time.LocalDateTime;

public interface DomainEvent {
    LocalDateTime eventDateTime();
}
