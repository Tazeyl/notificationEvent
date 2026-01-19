package sokolov.spring.eventnotificator.notification.api;

public record FieldChangeString(
        String oldValue,
        String newValue
) {
}
