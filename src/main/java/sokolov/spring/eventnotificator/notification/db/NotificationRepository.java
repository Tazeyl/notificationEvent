package sokolov.spring.eventnotificator.notification.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    List<NotificationEntity> findAllByUserId(Long userId);

    List<NotificationEntity> findAllByCreatedAtBefore(LocalDateTime createdAtBefore);

    void deleteAllByCreatedAtBefore(LocalDateTime createdAtBefore);

    List<NotificationEntity> findAllByUserIdAndIsReadFalse(Long userId, Boolean isRead);
}
