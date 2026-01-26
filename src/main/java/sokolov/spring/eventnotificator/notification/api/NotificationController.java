package sokolov.spring.eventnotificator.notification.api;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import sokolov.spring.eventnotificator.notification.domain.Notification;
import sokolov.spring.eventnotificator.notification.domain.NotificationService;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationController.class);

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority(\"USER\")")
    public ResponseEntity<List<NotificationDTO>> getAllNotificationByUser() {
        LOGGER.info("getAllNotificationByUser() :");

        return ResponseEntity.status(HttpStatus.OK).body(
                notificationService.getAllUnReadNotification().stream()
                        .map(this::to)
                        .toList()
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority(\"USER\")")
    public ResponseEntity<Void> setNotificationsRead(
            @RequestBody @Valid NotificationIds notifications
    ) {
        LOGGER.info("setAllNotificationByUser() :");
        notificationService.setNotificationsRead(notifications.notificationIds());


        return ResponseEntity.status(HttpStatus.OK).build();
    }


    private NotificationDTO to(Notification notification) {
        return new NotificationDTO(
                notification.eventId(),
                new FieldChangeString(notification.name().oldValue(), notification.name().newValue()),
                new FieldChangeInteger(notification.maxPlaces().oldValue(), notification.maxPlaces().newValue()),
                new FieldChangeDateTime(notification.date().oldValue(), notification.date().newValue()),
                new FieldChangeInteger(notification.cost().oldValue(), notification.cost().newValue()),
                new FieldChangeInteger(notification.duration().oldValue(), notification.duration().newValue()),
                new FieldChangeInteger(notification.locationId().oldValue(), notification.locationId().newValue())
        );
    }


}
