package sokolov.spring.eventnotificator.notification.domain;

import sokolov.spring.eventnotificator.notification.api.FieldChangeDateTime;
import sokolov.spring.eventnotificator.notification.api.FieldChangeInteger;
import sokolov.spring.eventnotificator.notification.api.FieldChangeString;

import java.time.LocalDateTime;

public record Notification(
        Long notificationId,
        Long eventId,
        Long userId,
        Long changedUserId,
        Long ownerId,
        LocalDateTime createdAt,
        Boolean isRead,
        FieldChangeString name,
        FieldChangeInteger maxPlaces,
        FieldChangeDateTime date,
        FieldChangeInteger cost,
        FieldChangeInteger duration,
        FieldChangeInteger locationId,
        FieldChangeString status) {
}
