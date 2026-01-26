package sokolov.spring.eventnotificator.notification.domain;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificationScheduling {

    private final NotificationService notificationService;


    public NotificationScheduling(NotificationService notificationService) {
        this.notificationService = notificationService;
    }


    @Scheduled(fixedRateString = "${notification.scheduling-time}" )
    public void scheduleNotification(){
        notificationService.scheduleNotification();
    }

}
