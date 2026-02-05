package com.lms.course_service.infrastructure.event;

import com.lms.course_service.infrastructure.config.KafkaTopics;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Properties;

@Slf4j
@Component
public class KafkaTopicInitializer implements ApplicationRunner {
    private final String bootstrapServers;

    public KafkaTopicInitializer(@Value("${spring.kafka.bootstrap-servers:localhost:9092}") String bootstrapServers) {
        this.bootstrapServers = bootstrapServers;
    }

    @Override
    public void run(ApplicationArguments args) {
        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

        try (AdminClient admin = AdminClient.create(props)) {
            NewTopic topic = new NewTopic(KafkaTopics.COURSE_EVENTS_TOPIC, 3, (short) 1);
            admin.createTopics(List.of(topic)).all().get();
            log.info("Kafka topic ensured: {}", KafkaTopics.COURSE_EVENTS_TOPIC);
        } catch (Exception e) {
            log.warn("Kafka topic initialization skipped/failed: {}", e.getMessage());
        }
    }
}
