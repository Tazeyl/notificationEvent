package sokolov.spring.eventnotificator.evensNotification;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import sokolov.spring.eventnotificator.notification.api.FieldChangeDateTime;
import sokolov.spring.eventnotificator.notification.api.FieldChangeInteger;
import sokolov.spring.eventnotificator.notification.api.FieldChangeString;
import sokolov.spring.eventnotificator.notification.domain.Notification;
import sokolov.spring.eventnotificator.notification.domain.NotificationService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


@Service
public class NotificationEventsService {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationEventsService.class);

    private final NotificationService notificationService;

    public NotificationEventsService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }


    public void saveNotificationEvent(NotificationEvent value) {
        LOGGER.info("get Notification {}", value);
        notificationService.saveAll(to(value));
    }

    private List<Notification> to(NotificationEvent notificationEvent) {
        List<Notification> result = new ArrayList<>();
        notificationEvent.registrUsersId().forEach(
                t -> result.add(new Notification(
                        null,
                        notificationEvent.eventId(),
                        t,
                        notificationEvent.changedUserId(),
                        notificationEvent.ownerId(),
                        parseStringToDate(notificationEvent.createdAt()),
                        false,
                        new FieldChangeString(notificationEvent.oldName(), notificationEvent.newName()),
                        new FieldChangeInteger(notificationEvent.oldMaxPlaces(), notificationEvent.newMaxPlaces()),
                        new FieldChangeDateTime(parseStringToDate(notificationEvent.oldDate()),
                                parseStringToDate(notificationEvent.newDate())),
                        new FieldChangeInteger(notificationEvent.oldCost(), notificationEvent.newCost()),
                        new FieldChangeInteger(notificationEvent.oldDuration(), notificationEvent.newDuration()),
                        new FieldChangeInteger(notificationEvent.oldLocationId().intValue(),
                                notificationEvent.newLocationId().intValue()),
                        new FieldChangeString(notificationEvent.oldStatus(), notificationEvent.newStatus())
                ))

        );

        return result;
    }


    private LocalDateTime parseStringToDate(String str) {
        return LocalDateTime.parse(str, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }


}
