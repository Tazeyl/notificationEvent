package sokolov.spring.eventnotificator.notification.domain;

import sokolov.spring.eventnotificator.notification.api.FieldChangeDateTime;
import sokolov.spring.eventnotificator.notification.api.FieldChangeInteger;
import sokolov.spring.eventnotificator.notification.api.FieldChangeString;

public record Notification(
        Long eventId,
        FieldChangeString name,
        FieldChangeInteger maxPlaces,
        FieldChangeDateTime date,
        FieldChangeInteger cost,
        FieldChangeInteger duration,
        FieldChangeInteger locationId) {
}
