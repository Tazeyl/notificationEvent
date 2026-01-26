package sokolov.spring.eventnotificator.schedule;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class SchedulerConfig {

    private final Integer eventSchedulingTime;
    private final Long lifeTime;

    public SchedulerConfig(
            @Value("${notification.scheduling-time}") Integer eventSchedulingTime,
            @Value("${notification.life-time-day}") Long lifeTime) {
        this.eventSchedulingTime = eventSchedulingTime;
        this.lifeTime = lifeTime;
    }

    public Integer getEventSchedulingTime() {
        return eventSchedulingTime;
    }

    public Long getLifeTime() {
        return lifeTime;
    }
}
