package us.vedran.notifications;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;

import java.util.concurrent.CountDownLatch;

@SpringBootApplication
public class NotificationsApplication implements ApplicationListener<ApplicationReadyEvent> {

    private static final Logger log = LoggerFactory.getLogger(NotificationsApplication.class);

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(NotificationsApplication.class, args);
        new CountDownLatch(1).await();
    }

    @Autowired
    private KafkaListenerEndpointRegistry registry;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        log.info("Active Kafka listeners: {}", registry.getListenerContainerIds());
    }
}