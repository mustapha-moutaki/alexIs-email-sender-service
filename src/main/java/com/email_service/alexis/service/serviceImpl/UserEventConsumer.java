package com.email_service.alexis.service.serviceImpl;

import com.email_service.alexis.event.UserCreatedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class UserEventConsumer {

    private final Logger logger = LoggerFactory.getLogger(UserEventConsumer.class);
    private final ObjectMapper objectMapper;

    public UserEventConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "user-events", groupId = "email-service")
    public void consumer(String message, Acknowledgment ack) {
        try {
            // 🔥 Convert JSON string → Object manually
            UserCreatedEvent event =
                    objectMapper.readValue(message, UserCreatedEvent.class);

            logger.info("✅ MESSAGE RECEIVED from topic 'user-events'");
            logger.info("   - Username: {}", event.getUsername());
            logger.info("   - Email: {}", event.getEmail());
            logger.info("   - Admin Email: {}", event.getAdminEmail());

            // TODO: Send email
            // TODO: Save log

            ack.acknowledge();
            logger.info("✅ Message acknowledged");

        } catch (Exception e) {
            logger.error("❌ Error processing message: {}", e.getMessage(), e);
        }
    }
}