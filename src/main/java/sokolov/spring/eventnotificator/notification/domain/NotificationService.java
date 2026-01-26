package sokolov.spring.eventnotificator.notification.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sokolov.spring.eventnotificator.notification.api.FieldChangeDateTime;
import sokolov.spring.eventnotificator.notification.api.FieldChangeInteger;
import sokolov.spring.eventnotificator.notification.api.FieldChangeString;
import sokolov.spring.eventnotificator.notification.db.NotificationEntity;
import sokolov.spring.eventnotificator.notification.db.NotificationRepository;
import sokolov.spring.eventnotificator.schedule.SchedulerConfig;
import sokolov.spring.eventnotificator.security.jwt.AuthenticationService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class NotificationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationService.class);
    private final AuthenticationService authenticationService;
    private final NotificationRepository notificationRepository;
    private final SchedulerConfig schedulerConfig;

    public NotificationService(AuthenticationService authenticationService, NotificationRepository notificationRepository, SchedulerConfig schedulerConfig) {
        this.authenticationService = authenticationService;
        this.notificationRepository = notificationRepository;
        this.schedulerConfig = schedulerConfig;
    }

    public List<Notification> getAllUnReadNotification() {

        Long userId = authenticationService.getCurrentUserId();

        return notificationRepository.findAllByUserIdAndIsReadFalse(userId, false).stream().map(this::to).toList();
    }

    private Notification to(NotificationEntity notificationEntity) {
        return new Notification(notificationEntity.getId(), notificationEntity.getEventId(), notificationEntity.getUserId(), notificationEntity.getChangedUserId(), notificationEntity.getOwnerId(), notificationEntity.getCreatedAt(), notificationEntity.getRead(), new FieldChangeString(notificationEntity.getOldName(), notificationEntity.getNewName()), new FieldChangeInteger(notificationEntity.getOldMaxPlaces(), notificationEntity.getNewMaxPlaces()), new FieldChangeDateTime(notificationEntity.getOldDate(), notificationEntity.getNewDate()), new FieldChangeInteger(notificationEntity.getOldCost(), notificationEntity.getNewCost()), new FieldChangeInteger(notificationEntity.getOldDuration(), notificationEntity.getNewDuration()), new FieldChangeInteger(notificationEntity.getOldLocationId().intValue(), notificationEntity.getNewLocationId().intValue()),
                new FieldChangeString(notificationEntity.getOldStatus() == null? null:
                        notificationEntity.getOldStatus().toString(),
                        notificationEntity.getNewStatus() == null? null: notificationEntity.getNewStatus().toString()));
    }

    private NotificationEntity from(Notification notification) {
        var result = new NotificationEntity();
        result.setEventId(notification.eventId());
        result.setUserId(notification.userId());
        result.setChangedUserId(notification.changedUserId());
        result.setOwnerId(notification.ownerId());
        result.setCreatedAt(notification.createdAt());
        result.setOldName(notification.name().oldValue());
        result.setNewName(notification.name().newValue());
        result.setOldMaxPlaces(notification.maxPlaces().oldValue());
        result.setNewMaxPlaces(notification.maxPlaces().newValue());
        result.setOldDate(notification.date().oldValue());
        result.setNewDate(notification.date().newValue());
        result.setOldCost(notification.cost().oldValue());
        result.setNewCost(notification.cost().newValue());
        result.setOldDuration(notification.duration().oldValue());
        result.setNewDuration(notification.duration().newValue());
        result.setOldLocationId(notification.locationId().oldValue().longValue());
        result.setNewLocationId(notification.locationId().newValue().longValue());
        result.setOldStatus(EventStatus.valueOf(notification.status().oldValue()));
        result.setNewStatus(EventStatus.valueOf(notification.status().newValue()));
        return result;
    }

    public void saveAll(List<Notification> notifications) {
        notifications.forEach(this::save);
    }

    public void save(Notification notification) {
        notificationRepository.save(from(notification));

    }

    @Transactional
    @Modifying
    public void setNotificationsRead(List<Long> notifications) {
        notifications.forEach(this::setNotificationRead);
    }

    @Transactional
    @Modifying
    public void setNotificationRead(Long notificationId) {
        Long currentUserId = authenticationService.getCurrentUserId();
        if (!notificationRepository.existsById(notificationId)) {
            LOGGER.error("Уведомление не найдено. user = {}, notificationId = {}", currentUserId, notificationId);
            return;
        }
        NotificationEntity notify = notificationRepository.getReferenceById(notificationId);

        if (!Objects.equals(notify.getUserId(), currentUserId)) {
            LOGGER.error("Уведомление не относится к пользователю = {}, notify = {}", currentUserId, notificationId);
            return;
        }

        notify.setRead(true);

    }

    public void scheduleNotification() {
        var time = LocalDateTime.now().minusDays(schedulerConfig.getLifeTime());
        LOGGER.info("Delete notifications before {}", time);
        notificationRepository.deleteAllByCreatedAtBefore(time);
    }
}
