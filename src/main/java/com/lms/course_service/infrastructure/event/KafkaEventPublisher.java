package com.lms.course_service.infrastructure.event;

import com.lms.course_service.domain.event.CourseCreatedEvent;
import com.lms.course_service.domain.event.CoursePublishedEvent;
import com.lms.course_service.domain.event.DomainEvent;
import com.lms.course_service.infrastructure.config.KafkaTopics;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Properties;
import java.util.concurrent.Future;

@Slf4j
@Component
public class KafkaEventPublisher {
    private final ObjectMapper objectMapper;
    private final Producer<String, String> producer;

    public KafkaEventPublisher(
            ObjectMapper objectMapper,
            @Value("${spring.kafka.bootstrap-servers:localhost:9092}") String bootstrapServers) {
        this.objectMapper = objectMapper;

        Properties props = new Properties();
        props.put("bootstrap.servers", bootstrapServers);
        props.put("acks", "all");
        props.put("key.serializer", StringSerializer.class.getName());
        props.put("value.serializer", StringSerializer.class.getName());

        this.producer = new KafkaProducer<>(props);
    }

    public void publish(DomainEvent event) {
        String topic = KafkaTopics.COURSE_EVENTS_TOPIC;
        String key = null;

        if (event instanceof CourseCreatedEvent created) {
            key = created.getCourseId();
        } else if (event instanceof CoursePublishedEvent published) {
            key = published.getCourseId();
        }

        String payload = toJson(event);
        producer.send(new ProducerRecord<>(topic, key, payload), (metadata, ex) -> {
            if (ex != null) {
                log.error("Failed to publish event {}", event.getEventType(), ex);
            } else if (metadata != null) {
                log.info("Event {} published to {}-{}", event.getEventType(), metadata.topic(), metadata.partition());
            }
        });
    }

    private String toJson(DomainEvent event) {
        try {
            return objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Failed to serialize event", e);
        }
    }

    @PreDestroy
    public void shutdown() {
        producer.flush();
        producer.close();
    }
}
