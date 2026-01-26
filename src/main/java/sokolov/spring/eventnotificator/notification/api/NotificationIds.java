package sokolov.spring.eventnotificator.notification.api;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record NotificationIds(
        @NotEmpty
        List<Long> notificationIds
) {
}
