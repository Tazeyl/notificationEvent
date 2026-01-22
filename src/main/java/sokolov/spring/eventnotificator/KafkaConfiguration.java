package sokolov.spring.eventnotificator;

import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;
import sokolov.spring.eventnotificator.evensNotification.NotificationEvent;


@Configuration
@EnableKafka
public class KafkaConfiguration {

    @Bean
    public ConsumerFactory<Long, NotificationEvent> consumerFactory(
            KafkaProperties kafkaProperties
    ) {

        var props = kafkaProperties.buildConsumerProperties();
        var consumerFactory = new DefaultKafkaConsumerFactory<Long, NotificationEvent>(props);
        consumerFactory.setValueDeserializer(new JacksonJsonDeserializer<>(NotificationEvent.class, false));

        return consumerFactory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, NotificationEvent> containerFactory(
            ConsumerFactory<Long, NotificationEvent> consumerFactory
    ) {
        var factory = new ConcurrentKafkaListenerContainerFactory<Long, NotificationEvent>();
        factory.setConsumerFactory(consumerFactory);
        return factory;
    }

}
