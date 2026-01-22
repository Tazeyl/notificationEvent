package sokolov.spring.eventnotificator.evensNotification;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final NotificationEventsService notificationService;

    public NotificationListener(NotificationEventsService notificationService) {
        this.notificationService = notificationService;
    }


    @KafkaListener(topics = "${kafka.topics.notification}", containerFactory = "containerFactory")
    public void listenerNotifications(
            ConsumerRecord<Long, NotificationEvent> record
    ) {
        notificationService.saveNotificationEvent(record.value());

    }


}
