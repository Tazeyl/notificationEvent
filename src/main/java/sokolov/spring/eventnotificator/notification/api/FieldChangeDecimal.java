package sokolov.spring.eventnotificator.notification.api;

public record FieldChangeDecimal(
        Float oldValue,
        Float newValue
) {
}
