package sokolov.spring.eventnotificator.notification.api;

import java.time.LocalDateTime;

public record FieldChangeDateTime(
        LocalDateTime oldValue,
        LocalDateTime newValue
) {
}
