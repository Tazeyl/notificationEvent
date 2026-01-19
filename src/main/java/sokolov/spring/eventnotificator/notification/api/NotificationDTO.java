package sokolov.spring.eventnotificator.notification.api;

/**
 * Нотификация с данными об изменении мероприятия, на который записан пользователь
 */
public record NotificationDTO(
        Long eventId,
        FieldChangeString name,
        FieldChangeInteger maxPlaces,
        FieldChangeDateTime date,
        FieldChangeInteger cost,
        FieldChangeInteger duration,
        FieldChangeInteger locationId
) {

}
