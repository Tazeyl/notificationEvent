package sokolov.spring.eventnotificator.notification.api;

public record FieldChangeInteger(
        Integer oldValue,
        Integer newValue
) {
}
