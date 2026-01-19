package sokolov.spring.eventnotificator.notification.domain;

import org.springframework.stereotype.Service;
import sokolov.spring.eventnotificator.notification.api.FieldChangeDateTime;
import sokolov.spring.eventnotificator.notification.api.FieldChangeInteger;
import sokolov.spring.eventnotificator.notification.api.FieldChangeString;
import sokolov.spring.eventnotificator.notification.db.NotificationEntity;
import sokolov.spring.eventnotificator.notification.db.NotificationRepository;
import sokolov.spring.eventnotificator.security.jwt.AuthenticationService;

import java.util.List;

@Service
public class NotificationService {

    private final AuthenticationService authenticationService;
    private final NotificationRepository notificationRepository;

    public NotificationService(AuthenticationService authenticationService, NotificationRepository notificationRepository) {
        this.authenticationService = authenticationService;
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getAllNotification(){

        Long userId  = authenticationService.getCurrentUserId();

        return notificationRepository.findAllByUserId(userId)
                .stream()
                .map(this::to)
                .toList();
    }

    private Notification to (NotificationEntity notificationEntity){
        return new Notification(
                notificationEntity.getEventId(),
                new FieldChangeString(notificationEntity.getOldName(), notificationEntity.getNewName()),
                new FieldChangeInteger(notificationEntity.getOldMaxPlaces(), notificationEntity.getNewMaxPlaces()),
                new FieldChangeDateTime(notificationEntity.getOldDate(), notificationEntity.getNewDate()),
                new FieldChangeInteger(notificationEntity.getOldCost(), notificationEntity.getNewCost()),
                new FieldChangeInteger(notificationEntity.getOldDuration(), notificationEntity.getNewDuration()),
                new FieldChangeInteger(notificationEntity.getOldLocationId().intValue(),
                        notificationEntity.getNewLocationId().intValue())
        );


    }
}
